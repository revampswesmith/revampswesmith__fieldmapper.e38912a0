/*
 * Licensed to Elasticsearch under one or more contributor
 * license agreements. See the NOTICE file distributed with
 * this work for additional information regarding copyright
 * ownership. Elasticsearch licenses this file to you under
 * the Apache License, Version 2.0 (the "License"); you may
 * not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

import java.lang.Integer;

/**
 * Named analyzer is an analyzer wrapper around an actual analyzer ({@link #analyzer} that is associated
 * with a name ({@link #name()}.
 */
public class Analyzer {

    private String name;
    private AnalyzerScope scope;
    private Analyzer analyzer;
    private int positionIncrementGap;

    public Analyzer(Analyzer analyzer, int positionIncrementGap) {
        this(analyzer.name(), analyzer.scope(), analyzer.analyzer(), positionIncrementGap);
    }

    public Analyzer(String name, AnalyzerScope scope, Analyzer analyzer) {
        this(name, scope, analyzer, Integer.MIN_VALUE);
    }

    public Analyzer(String name, AnalyzerScope scope, Analyzer analyzer, int positionIncrementGap) {
        this.name = name;
        this.scope = scope;
        this.analyzer = analyzer;
        this.positionIncrementGap = positionIncrementGap;
    }

    /**
     * The name of the analyzer.
     */
    public String name() {
        return this.name;
    }

    /**
     * The scope of the analyzer.
     */
    public AnalyzerScope scope() {
        return this.scope;
    }

    /**
     * The actual analyzer.
     */
    public Analyzer analyzer() {
        return this.analyzer;
    }

    protected Analyzer getWrappedAnalyzer(String fieldName) {
        return this.analyzer;
    }

    public int getPositionIncrementGap(String fieldName) {
        if (positionIncrementGap != Integer.MIN_VALUE) {
            return positionIncrementGap;
        }
        return 0;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Analyzer)) return false;
        Analyzer other_analyzer = (Analyzer) o;
        boolean val_eq = other_analyzer.name.equals(name) && other_analyzer.scope.equals(scope);
        if (other_analyzer.analyzer != null) {
            val_eq = val_eq && other_analyzer.analyzer.equals(analyzer);
        } else {
            val_eq = val_eq && analyzer == null;
        }
        return val_eq && positionIncrementGap == other_analyzer.positionIncrementGap;
    }
}