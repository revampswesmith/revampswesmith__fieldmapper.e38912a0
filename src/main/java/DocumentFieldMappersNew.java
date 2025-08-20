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

public class DocumentFieldMappersNew {

    /** Full field name to mapper */
    public Set<Mapper> mappers;

    public FieldNameAnalyzer indexAnalyzer;
    public FieldNameAnalyzer searchAnalyzer;

    public DocumentFieldMappersNew() {
        this.mappers = new Set<>();
        this.indexAnalyzer = new FieldNameAnalyzer();
        this.searchAnalyzer = new FieldNameAnalyzer();
    }

    public void VOLT_DocumentFieldMappersNewCons(Set<Mapper> fieldMappers,
                                              FieldNameAnalyzer indexAnalyzer,
                                              FieldNameAnalyzer searchAnalyzer) {
        this.mappers = fieldMappers;
        this.indexAnalyzer = indexAnalyzer;
        this.searchAnalyzer = searchAnalyzer;
    }

    public DocumentFieldMappersNew(Set<Mapper> fieldMappers,
                                   FieldNameAnalyzer indexAnalyzer,
                                   FieldNameAnalyzer searchAnalyzer) {
        this.mappers = fieldMappers;
        this.indexAnalyzer = indexAnalyzer;
        this.searchAnalyzer = searchAnalyzer;
    }

    public void addingMaps(List<Mapper> mappers) {
        for (Mapper mapper : mappers) {
            if (mapper.isField()) {
                this.mappers.add(mapper);
                this.indexAnalyzer.put(mapper.getFieldName(), mapper.getIndexAnalyzer());
                this.searchAnalyzer.put(mapper.getFieldName(), mapper.getSearchAnalyzer());
            }
        }
    }

    public void addMapper(Mapper mapper) {
        if (mapper.isField()) {
            this.mappers.add(mapper);
            this.indexAnalyzer.put(mapper.getFieldName(), mapper.getIndexAnalyzer());
            this.searchAnalyzer.put(mapper.getFieldName(), mapper.getSearchAnalyzer());
        }
    }

    /**
     * Returns the leaf mapper associated with this field name. Note that the returned mapper
     * could be either a concrete {@link FieldMapper}, or a {@link FieldAliasMapper}.
     *
     * To access a field's type information, {@link MapperService#fullName} should be used instead.
     */
    public Mapper getMapper(String field) {
        for (Mapper m : mappers) {
            if (m.isField() && m.name().equals(field)) {
                return m;
            }
        }
        return null;
    }

    /**
     * A smart analyzer used for indexing that takes into account specific analyzers configured
     * per {@link FieldMapper}.
     */
    public FieldNameAnalyzer indexAnalyzer() {
        return this.indexAnalyzer;
    }

    /**
     * A smart analyzer used for searching that takes into account specific analyzers configured
     * per {@link FieldMapper}.
     */
    public FieldNameAnalyzer searchAnalyzer() {
        return this.searchAnalyzer;
    }
}