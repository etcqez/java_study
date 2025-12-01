package proxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class VehicleProxyProvider {

    // 表示真正要执行的对象，该对象实现了Vehicle接口
    private Vehicle target_vehicle;

    public VehicleProxyProvider(Vehicle target_vehicle) {
        this.target_vehicle = target_vehicle;
    }

    // 编写一个方法，可以返回一个代理对象
    public Vehicle getProxy() {

        ClassLoader classLoader = target_vehicle.getClass().getClassLoader();

        Class<?>[] interfaces = target_vehicle.getClass().getInterfaces();
        /*
            public static Object newProxyInstance(ClassLoader loader,
                                          Class<?>[] interfaces,
                                          InvocationHandler h)
            1. Class<?>[] interfaces 就是将来要代理的接口信息
            2. InvocationHandler 调用处理器/对象 有一个非常重要的方法invoke
            3. invoke()是将来执行我们的target_vehicle的方法时，会调用到
                1. 就是通过代理对象调用方法时代理对象的的方法
                2. 传入的参数
                3. 返回的是执行后的结果

         */
        Vehicle proxy = (Vehicle)Proxy.newProxyInstance(classLoader, interfaces,
                new InvocationHandler() {
                    @Override
                    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {

                        System.out.println("交通工具开始运行了");
                        // public abstract void proxy.Vehicle.run()
                        // method就是接口方法的方法对象
                        // target_vehicle 是car对象
                        // args 参数是null
                        Object result = method.invoke(target_vehicle, args);
                        System.out.println("交通工具停止运行了");
                        return result;
                    }
                });
        return proxy;
    }
}
