/*
 *  Copyright 2009-2016 Weibo, Inc.
 *
 *    Licensed under the Apache License, Version 2.0 (the "License");
 *    you may not use this file except in compliance with the License.
 *    You may obtain a copy of the License at
 *
 *        http://www.apache.org/licenses/LICENSE-2.0
 *
 *    Unless required by applicable law or agreed to in writing, software
 *    distributed under the License is distributed on an "AS IS" BASIS,
 *    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *    See the License for the specific language governing permissions and
 *    limitations under the License.
 */
package com.weibo.motan.benchmark;

import java.text.MessageFormat;
import java.util.List;

public class ClientStatistics {

    public int statisticTime;

    // [0,1]
    public long above0sum;

    // (1,5]
    public long above1sum;

    // (5,10]
    public long above5sum;

    // (10,50]
    public long above10sum;

    // (50,100]
    public long above50sum;

    // (100,500]
    public long above100sum;

    // (500,1000]
    public long above500sum;

    // > 1000
    public long above1000sum;

    public long maxTPS = 0;

    public long minTPS = 0;

    public long succTPS = 0;

    public long succRT = 0;

    public long errTPS = 0;

    public long errRT = 0;

    public long allTPS = 0;

    public long allRT = 0;

    public List<RunnableStatistics> statistics;

    public ClientStatistics(List<RunnableStatistics> statistics) {
        this.statistics = statistics;
        statisticTime = statistics.get(0).statisticTime;
    }

    public void collectStatistics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void printStatistics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
