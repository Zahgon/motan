package com.weibo.api.motan.filter;

import com.weibo.api.motan.core.extension.SpiMeta;
import com.weibo.api.motan.exception.MotanAbstractException;
import com.weibo.api.motan.exception.MotanBizException;
import com.weibo.api.motan.exception.MotanServiceException;
import com.weibo.api.motan.rpc.Caller;
import com.weibo.api.motan.rpc.Request;
import com.weibo.api.motan.rpc.Response;
import com.weibo.api.motan.util.MotanFrameworkUtil;
import org.apache.commons.lang3.StringUtils;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Pattern;

/**
 * @author zhanglei28
 * @date 2023/10/31.
 */
@SpiMeta(name = "faultInjection")
public class FaultInjectionFilter implements Filter {

    @Override
    public Response filter(Caller<?> caller, Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class FaultInjectionConfig {

        //rule id.
        public String id;

        public String servicePattern;

        public String methodPattern;

        // Delay ratio. For example, 0.25 means that the time-consuming delay is 0.25 times the actual time-consuming time.
        public float delayRatio;

        // Specify the delay time(ms), for example, 1000 means a delay of 1 second based on the actual time taken. The delay includes remote exceptions.
        public long delayTime;

        // Inject exception percentage. For example, setting it to 25 means that 25% of requests will return active exceptions. Percentages are used to facilitate calculations.
        public int exceptionPercent;

        // Expected execution time when injecting an exception
        public long exceptionTime;

        // Specifies the exception type when injecting exceptions.
        public String exceptionType;

        private Class<? extends Exception> exceptionClass;

        public boolean isMatch(String service, String method) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private boolean isMatch0(String pattern, String str) {
            if (StringUtils.isNotBlank(pattern)) {
                return Pattern.matches(pattern, str);
            }
            return false;
        }

        public Exception getException() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private boolean shouldException() {
            if (exceptionPercent > 0) {
                if (exceptionPercent >= 100) {
                    return true;
                }
                return exceptionPercent > ThreadLocalRandom.current().nextInt(100);
            }
            return false;
        }

        public long getDelayTime(long responseTime) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getExceptionTime() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        public void init() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class FaultInjectionUtil {

        private static final String SEPARATOR = "-";

        private static final FaultInjectionConfig NOT_MATCH = new FaultInjectionConfig();

        // Fault injection configuration matching cache
        private static final ConcurrentHashMap<String, FaultInjectionConfig> matchCache = new ConcurrentHashMap<>();

        private static List<FaultInjectionConfig> configList;

        // The configs to be updated must be complete configs，incremental updates are not supported.
        // Configs are regular expressions, multiple configs need to ensure matching order.
        // The fuzzy matching rules should after exact matching rules, the service rules should after the method matching rules.
        public static void updateConfigs(List<FaultInjectionConfig> configList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static void clearConfigs() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        // get all configs
        public static List<FaultInjectionConfig> getConfigs() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static FaultInjectionConfig getGlobalFaultInjectionConfig(String service, String method) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
