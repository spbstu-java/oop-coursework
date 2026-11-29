package coursework;

import java.io.IOException;
import java.net.URL;
import java.net.URLClassLoader;

final class LabPanelLoader {
    private static final ClassLoader APP_LOADER = LabPanelLoader.class.getClassLoader();

    // Do not delegate laboratory classes to the application classpath,
    // which contains several versions of org.laba.Hero and org.laba.Main.
    private static final ClassLoader SHARED_LOADER = new ClassLoader(ClassLoader.getPlatformClassLoader()) {
        @Override
        protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
            if (isShared(name, LabPanel.class) || isShared(name, ConsoleCapture.class)) {
                return APP_LOADER.loadClass(name);
            }
            return super.loadClass(name, resolve);
        }
    };

    private LabPanelLoader() {}

    static LabPanel create(String number) throws ReflectiveOperationException, IOException {
        String className = "coursework.Lab" + number + "Panel";
        URL classFile = APP_LOADER.getResource(className.replace('.', '/') + ".class");
        if (classFile == null || !"file".equals(classFile.getProtocol())) {
            throw new ClassNotFoundException(className + " (нужны скомпилированные классы модуля)");
        }

        // The class file is one package directory below the module output root.
        URL moduleOutput = new URL(classFile, "../");
        URLClassLoader loader = new URLClassLoader(new URL[]{moduleOutput}, SHARED_LOADER);
        try {
            return Class.forName(className, true, loader).asSubclass(LabPanel.class)
                    .getConstructor().newInstance();
        } catch (ReflectiveOperationException | RuntimeException | LinkageError exception) {
            try {
                loader.close();
            } catch (IOException closeError) {
                exception.addSuppressed(closeError);
            }
            throw exception;
        }
    }

    private static boolean isShared(String name, Class<?> type) {
        return name.equals(type.getName()) || name.startsWith(type.getName() + "$");
    }
}
