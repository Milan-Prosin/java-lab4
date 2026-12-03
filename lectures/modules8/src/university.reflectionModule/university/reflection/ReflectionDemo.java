package university.reflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

public class ReflectionDemo {
    public static void main(String[] args) throws Exception {
        Class<?> recordClass = Class.forName("university.student.records.StudentRecord");
        Constructor<?> constructor = recordClass.getConstructor(String.class, int.class);
        Object record = constructor.newInstance("Ivan", 95);

        for (Field field : recordClass.getDeclaredFields()) {
            field.setAccessible(true);
            System.out.println("Поле " + field.getName() + " = " + field.get(record));
        }

        Class<?> mainClass = Class.forName("university.Main");
        try {
            Field secret = mainClass.getDeclaredField("SECRET");
            secret.setAccessible(true);
            System.out.println(secret.get(null));
        } catch (RuntimeException e) {
            System.out.println("Пакет university не відкритий: " + e.getClass().getSimpleName());
        }
    }
}
