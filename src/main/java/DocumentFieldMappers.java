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

import java.util.*;

public class DocumentFieldMappers {

    /** Full field name to mapper */
    public Map<String, Mapper> fieldMappers;

    public DocumentFieldMappers() {
        this.fieldMappers = new Map<>();
    }

    public void REVAMP_DocumentFieldMappersCons(Map<String, Mapper> fieldMappers) {
        this.fieldMappers = fieldMappers;
    }

    public void addingMaps(List<Mapper> mappers) {
        for (Mapper mapper : mappers) {
            if (mapper.isField()) {
                this.fieldMappers.put(mapper.name(), mapper);
            }
        }
    }

    public void addMapper(Mapper mapper) {
        if (mapper.isField()) {
            this.fieldMappers.put(mapper.name(), mapper);
        }
    }

    /**
     * Returns the leaf mapper associated with this field name. Note that the returned mapper
     * could be either a concrete {@link FieldMapper}, or a {@link FieldAliasMapper}.
     *
     * To access a field's type information, {@link MapperService#fullName} should be used instead.
     */
    public Mapper getMapper(String field) {
        return fieldMappers.get(field);
    }

    /**
     * A smart analyzer used for indexing that takes into account specific analyzers configured
     * per {@link FieldMapper}.
     */
    public FieldNameAnalyzer indexAnalyzer() {
        FieldNameAnalyzer analyzer = new FieldNameAnalyzer();
        for (String name : fieldMappers) {
            Mapper m = fieldMappers.get(name);
            analyzer.put(m.getFieldName(), m.getIndexAnalyzer());
        }
        return analyzer;
    }

    /**
     * A smart analyzer used for searching that takes into account specific analyzers configured
     * per {@link FieldMapper}.
     */
    public FieldNameAnalyzer searchAnalyzer() {
        FieldNameAnalyzer analyzer = new FieldNameAnalyzer();
        for (String name : fieldMappers) {
            Mapper m = fieldMappers.get(name);
            analyzer.put(m.getFieldName(), m.getSearchAnalyzer());
        }
        return analyzer;
    }
}