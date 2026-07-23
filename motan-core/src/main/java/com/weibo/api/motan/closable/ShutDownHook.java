package com.weibo.api.motan.closable;

import com.weibo.api.motan.util.LoggerUtil;
import java.util.ArrayList;
import java.util.Collections;

/**
 * @author zhanran
 * Date: 2017/5/24
 * add a shutDownHook to close some global resources
 */
public class ShutDownHook extends Thread {

    //Smaller the priority is,earlier the resource is to be closed,default Priority is 20
    private static final int DEFAULT_PRIORITY = 20;

    //only global resource should be register to ShutDownHook,don't register connections to it.
    private static ShutDownHook instance;

    private ArrayList<closableObject> resourceList = new ArrayList<closableObject>();

    private ShutDownHook() {
    }

    private static void init() {
        if (instance == null) {
            instance = new ShutDownHook();
            LoggerUtil.info("ShutdownHook is initialized");
        }
    }

    public static void runHook(boolean sync) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void registerShutdownHook(Closable closable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static synchronized void registerShutdownHook(Closable closable, int priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //synchronized method to close all the resources in the list
    private synchronized void closeAll() {
        Collections.sort(resourceList);
        LoggerUtil.info("Start to close global resource due to priority");
        for (closableObject resource : resourceList) {
            try {
                resource.closable.close();
            } catch (Exception e) {
                LoggerUtil.error("Failed to close " + resource.closable.getClass(), e);
            }
            LoggerUtil.info("Success to close " + resource.closable.getClass());
        }
        LoggerUtil.info("Success to close all the resource!");
        resourceList.clear();
    }

    private static class closableObject implements Comparable<closableObject> {

        Closable closable;

        int priority;

        public closableObject(Closable closable, int priority) {
            this.closable = closable;
            this.priority = priority;
        }

        @Override
        public int compareTo(closableObject o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
