import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Demo {
    public static void main(String[] args) {
        
        SamplePOJO obj = new SamplePOJO(1, "Sample");
        System.out.println(obj);

        // Getting the class
        Class<?> clazz = obj.getClass();
        System.out.println(clazz);

        // Getting the fields
        Field[] fields = clazz.getDeclaredFields();
        for (int i = 0; i < fields.length; i ++) 
            System.out.println(fields[i].getName());

        for (Field field : fields) {
            if (field.getName().equals("name"))
                try {
                    field.setAccessible(true);
                    field.set(obj, "Sample New");
                } catch (IllegalArgumentException e) {
                    e.printStackTrace();
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                }
        }

        System.out.println(obj);

        // Getting the methods
        for (Method method : clazz.getDeclaredMethods())
            System.out.println(method.getName());

        // Invoking a method
        for (Method method : clazz.getDeclaredMethods())
            // if (method.getName().equals("sayHello"))
            //     try {
            //         method.invoke(obj);
            //     } catch (IllegalAccessException e) {
            //         // TODO Auto-generated catch block
            //         e.printStackTrace();
            //     } catch (InvocationTargetException e) {
            //         // TODO Auto-generated catch block
            //         e.printStackTrace();
            //     }

            if (method.getName().equals("staticMethod"))
                try {
                    method.invoke(null);
                } catch (IllegalAccessException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                } catch (InvocationTargetException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
    }
}
