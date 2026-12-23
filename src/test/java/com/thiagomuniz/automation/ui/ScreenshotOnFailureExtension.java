package com.thiagomuniz.automation.ui;

import com.thiagomuniz.automation.utils.ScreenshotUtil;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.WebDriver;

import java.lang.reflect.Field;
import java.util.Optional;

/** JUnit 5 watcher that saves a screenshot whenever a UI test fails. */
public class ScreenshotOnFailureExtension implements TestWatcher {

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        System.out.println("::error title=Test failed: " + context.getDisplayName()
                + "::" + String.valueOf(cause).replace("\n", " "));
        context.getTestInstance().ifPresent(instance -> {
            try {
                Field field = findDriverField(instance.getClass());
                field.setAccessible(true);
                WebDriver driver = (WebDriver) field.get(instance);
                if (driver != null) {
                    String name = context.getDisplayName().replaceAll("[^a-zA-Z0-9-]", "_");
                    System.out.println("Test failed, screenshot saved: "
                            + ScreenshotUtil.capture(driver, name));
                }
            } catch (ReflectiveOperationException e) {
                System.out.println("Could not capture failure screenshot: " + e.getMessage());
            }
        });
    }

    private Field findDriverField(Class<?> type) throws NoSuchFieldException {
        Class<?> current = type;
        while (current != null) {
            try {
                return current.getDeclaredField("driver");
            } catch (NoSuchFieldException e) {
                current = current.getSuperclass();
            }
        }
        throw new NoSuchFieldException("driver");
    }
}
