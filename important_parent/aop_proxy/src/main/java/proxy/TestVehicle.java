package proxy;

import org.junit.Test;

public class TestVehicle {

    @Test
    public void run() {
        Vehicle vehicle = new Car();
        vehicle.run();
    }

    @Test
    public void proxyRun() {
        Vehicle vehicle = new Car();

        VehicleProxyProvider vehicleProxyProvider = new VehicleProxyProvider(vehicle);

        // 1. proxy编译类型 Vehicle
        // 2. 运行类型是com.sun.proxy.$Proxy4
        Vehicle proxy = vehicleProxyProvider.getProxy();
        System.out.println("proxy的运行类型是 " + proxy.getClass());

        proxy.run();
    }
}
