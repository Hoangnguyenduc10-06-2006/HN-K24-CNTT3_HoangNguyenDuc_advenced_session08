package XuatSac.XuatSac2;

import XuatSac.XuatSac2.factory.*;

import java.util.HashMap;
import java.util.Map;

public class OrderService {

    private static final Map<Integer, SalesChannelFactory> factoryMap = new HashMap<>();

    static {
        factoryMap.put(1, new WebsiteFactory());
        factoryMap.put(2, new MobileAppFactory());
        factoryMap.put(3, new POSFactory());
    }

    public static void registerFactory(int key, SalesChannelFactory factory) {
        factoryMap.put(key, factory);
    }

    public static SalesChannelFactory createFactory(int key) {
        return factoryMap.get(key);
    }
}