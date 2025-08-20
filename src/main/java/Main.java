import org.sosy_lab.sv_benchmarks.Verifier;

public class Main {
    public static void main(String[] args) {
        testConstructor();
        testAddMapper();
        testAddingMaps();
        testGetMapper();
    }

    public static void testConstructor() {
        DocumentFieldMappers o = new DocumentFieldMappers();
        Verifier.assume(cex_harness(o));
        DocumentFieldMappersNew n = new DocumentFieldMappersNew();
        assert(check(o, n));
//        assert m.consistencyCheck();
    }

    public static void testGetMapper() {
        String n1 = genRandomString(0);
        String n2 = genRandomString(1);
        String n3 = genRandomString(2);
        String n4 = genRandomString(3);
        String n5 = genRandomString(4);
        String n6 = genRandomString(5);
        String n7 = genRandomString(6);
        AnalyzerScope s1 = genRandomScope(n1);

        Analyzer a1 = new Analyzer(n1, s1, null, Verifier.nondetInt());
        Analyzer a2 = new Analyzer(n2, s1, null, Verifier.nondetInt());
        Analyzer a3 = new Analyzer(n3, s1, null, Verifier.nondetInt());
        Analyzer a4 = new Analyzer(n4, s1, null, Verifier.nondetInt());
        Analyzer a5 = new Analyzer(n5, s1, null, Verifier.nondetInt());
        Analyzer a6 = new Analyzer(n6, s1, null, Verifier.nondetInt());

        MappedFieldType typ1 = genRandomMappedFieldType(n1, n2, true, a1, a2);
        MappedFieldType typ2 = genRandomMappedFieldType(n3, n4, true, a3, a4);


        Mapper m1 = new Mapper(true, false, n1, typ1);
        Mapper m2 = new Mapper(true, false, n2, typ2);
//        Mapper m1 = genRandomMapper(n1, n2, Verifier.nondetBoolean(), typ1, typ2, Verifier.nondetBoolean(), Verifier.nondetBoolean());
//        Mapper m2 = genRandomMapper(n3, n4, Verifier.nondetBoolean(), typ1, typ2, Verifier.nondetBoolean(), Verifier.nondetBoolean());
        Map<String, Mapper> mapper = genRandomMappersFull(m1, m2, Verifier.nondetBoolean(), Verifier.nondetBoolean());
        Set<Mapper> mapperSet = genRandomMapperSetFull(m1, m2, Verifier.nondetBoolean(), Verifier.nondetBoolean());
        Map<String, Analyzer> indexAnalyzeMap = genRandomAnalyzerMapFull(n1, n3, a1, a3, Verifier.nondetBoolean(), Verifier.nondetBoolean());
        Map<String, Analyzer> searchAnalyzeMap = genRandomAnalyzerMapFull(n1, n3, a2, a4, Verifier.nondetBoolean(), Verifier.nondetBoolean());
        FieldNameAnalyzer fa1 = new FieldNameAnalyzer(indexAnalyzeMap);
        FieldNameAnalyzer fa2 = new FieldNameAnalyzer(searchAnalyzeMap);
        DocumentFieldMappers o = new DocumentFieldMappers();
        DocumentFieldMappersNew n = new DocumentFieldMappersNew(mapperSet, fa1, fa2);
        o.REVAMP_DocumentFieldMappersCons(mapper);
        Verifier.assume (check(o, n));
        String s = genRandomString(Verifier.nondetInt());
        Mapper res1 = o.getMapper(s);
        boolean b = cex_harness(o);
        Verifier.assume(b);
        Mapper res2 = n.getMapper(s);
        assert object_equals(res1, res2);
    }

    public static void testIndexAnalyzer() {
        DocumentFieldMappers o = nondetDocumentFieldMappers(1);
        DocumentFieldMappersNew n = nondetDocumentFieldMappersNew(1);
        Verifier.assume(check(o, n));
        FieldNameAnalyzer r1 = o.indexAnalyzer();
        Verifier.assume(cex_harness(o));
        FieldNameAnalyzer r2 = n.indexAnalyzer();
        assert (r1.equals(r2));
        assert(check(o, n));
    }

    public static void testSearchAnalyzer() {
        DocumentFieldMappers o = nondetDocumentFieldMappers(1);
        DocumentFieldMappersNew n = nondetDocumentFieldMappersNew(1);
        Verifier.assume(check(o, n));
        FieldNameAnalyzer r1 = o.searchAnalyzer();
        Verifier.assume(cex_harness(o));
        FieldNameAnalyzer r2 = n.searchAnalyzer();
        assert (r1.equals(r2));
        assert(check(o, n));
    }

    public static AnalyzerScope nondetAnalyzerScope(int depth) {
        String v0 = nondetString(Verifier.nondetInt());
        return new AnalyzerScope(v0);
    }

    public static Analyzer nondetAnalyzer(int depth) {
        String v0 = nondetString(Verifier.nondetInt());
        AnalyzerScope v1 = nondetAnalyzerScope(depth);
        Analyzer r = new Analyzer(v0, v1, null);
        return r;
    }

    public static MappedFieldType nondetMappedFieldType(int depth) {
        String v0 = nondetString(Verifier.nondetInt());
        Analyzer v1 = nondetAnalyzer(depth);
        Analyzer v2 = nondetAnalyzer(depth);
        Verifier.assume(v1.name().equals(v0) && v2.name().equals(v0));
        return new MappedFieldType(v0, v1, v2);
    }

    public static Mapper nondetMapper(int depth) {
        String v0 = nondetString(Verifier.nondetInt());
        MappedFieldType v1 = nondetMappedFieldType(depth);
        return new Mapper(Verifier.nondetBoolean(), Verifier.nondetBoolean(), v0, v1);
    }

    public static Set<Mapper> nondetSet_Mapper(int depth) {
        Set<Mapper> r = new Set<>();
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                Mapper v0 = nondetMapper(depth);
                r.add(v0);
            }
            i++;
        }
        return r;
    }

    public static FieldNameAnalyzer nondetFieldNameAnalyzer(int depth) {
        FieldNameAnalyzer r = new FieldNameAnalyzer();
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                String v0 = nondetString(Verifier.nondetInt());
                Analyzer a = nondetAnalyzer(depth);
                r.put(v0, a);
            }
            i++;
        }
        return r;
    }

    public static DocumentFieldMappersNew nondetDocumentFieldMappersNew(int depth) {
        Set<Mapper> v0 = nondetSet_Mapper(depth);
        FieldNameAnalyzer v1 = nondetFieldNameAnalyzer(depth);
        FieldNameAnalyzer v2 = nondetFieldNameAnalyzer(depth);
        return new DocumentFieldMappersNew(v0, v1, v2);
    }

    public static DocumentFieldMappers nondetDocumentFieldMappers(int depth) {
        DocumentFieldMappers r = new DocumentFieldMappers();
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                Mapper v0 = nondetMapper(depth);
                r.addMapper(v0);
            }
            i++;
        }
        return r;
    }

    public static void testAddMapper() {
        DocumentFieldMappers o = nondetDocumentFieldMappers(0);
        DocumentFieldMappersNew n = nondetDocumentFieldMappersNew(0);
        Verifier.assume(check(o, n));
        Mapper m = nondetMapper(1);
        Verifier.assume(!o.fieldMappers.containsKey(m.name()));
        o.addMapper(m);
        Verifier.assume(cex_harness(o));
        n.addMapper(m);
        assert(check(o, n));
    }

    public static void testAddingMaps() {
        DocumentFieldMappers o = nondetDocumentFieldMappers(0);
        DocumentFieldMappersNew n = nondetDocumentFieldMappersNew(0);
        Verifier.assume(check(o, n));
        List<Mapper> maps = nondetList_Mapper(1);
        o.addingMaps(maps);
        Verifier.assume(cex_harness(o));
        n.addingMaps(maps);
        assert(check(o, n));
    }

    public static List<Mapper> nondetList_Mapper(int depth) {
        List<Mapper> r = new List<>();
        if (Verifier.nondetBoolean()) {
            Mapper v0 = nondetMapper(2);
            r.add(v0);
        }
        return r;
    }

    private static boolean distinct_maps(List<Mapper> maps) {
        Set<String> fieldNames = new Set<>();
        Set<String> names = new Set<>();
        for (Mapper map : maps) {
            if (fieldNames.contains(map.getFieldName()))
                return false;
            if (names.contains(map.name()))
                return false;
            fieldNames.add(map.getFieldName());
            names.add(map.name());
        }
        return true;
    }

//    public static void testGetMapper() {
//        DocumentFieldMappers o = nondetDocumentFieldMappers(1);
//        DocumentFieldMappersNew n = nondetDocumentFieldMappersNew(1);
//        Verifier.assume(check(o, n));
//        String v0 = nondetString(Verifier.nondetInt());
//        Mapper r1 = o.getMapper(v0);
//        Verifier.assume(cex_harness(o));
//        Mapper r2 = n.getMapper(v0);
//        assert(check(o, n));
//        assert(object_equals(r1, r2));
//    }

//    public static void testAddMapper() {
//        String n1 = genRandomString(0);
//        String n2 = genRandomString(1);
//        String n3 = genRandomString(2);
//        String n4 = genRandomString(3);
//        String n5 = genRandomString(4);
//        String n6 = genRandomString(5);
//        String n7 = genRandomString(6);
//        AnalyzerScope s1 = genRandomScope(n1);
//
//        Analyzer a1 = new Analyzer(n1, s1, null, Verifier.nondetInt());
//        Analyzer a2 = new Analyzer(n2, s1, null, Verifier.nondetInt());
//        Analyzer a3 = new Analyzer(n3, s1, null, Verifier.nondetInt());
//        Analyzer a4 = new Analyzer(n4, s1, null, Verifier.nondetInt());
//
//        MappedFieldType typ1 = genRandomMappedFieldType(n1, n2, Verifier.nondetBoolean(), a1, a2);
//        MappedFieldType typ2 = genRandomMappedFieldType(n3, n4, Verifier.nondetBoolean(), a3, a4);
//        Mapper m1 = new Mapper(true, false, n1, typ1);
//        Mapper m2 = new Mapper(Verifier.nondetBoolean(), false, n2, typ2);
////        Mapper m1 = genRandomMapper(n1, n2, Verifier.nondetBoolean(), typ1, typ2, Verifier.nondetBoolean(), Verifier.nondetBoolean());
////        Mapper m2 = genRandomMapper(n3, n4, Verifier.nondetBoolean(), typ1, typ2, Verifier.nondetBoolean(), Verifier.nondetBoolean());
//        Map<String, Mapper> mapper = genRandomMappers(m1, Verifier.nondetBoolean());
//        Set<Mapper> mapperSet = genRandomMapperSet(m1, Verifier.nondetBoolean());
//        Map<String, Analyzer> indexAnalyzeMap = genRandomAnalyzerMap(Verifier.nondetBoolean(), n1, a1);
//        Map<String, Analyzer> searchAnalyzeMap = genRandomAnalyzerMap(Verifier.nondetBoolean(), n1, a2);
//        FieldNameAnalyzer fa1 = new FieldNameAnalyzer(indexAnalyzeMap);
//        FieldNameAnalyzer fa2 = new FieldNameAnalyzer(searchAnalyzeMap);
//        DocumentFieldMappers o = new DocumentFieldMappers();
//        DocumentFieldMappersNew n = new DocumentFieldMappersNew();
//        o.VOLT_DocumentFieldMappersCons(mapper);
//        n.VOLT_DocumentFieldMappersNewCons(mapperSet, fa1, fa2);
//        Verifier.assume (check(o, n));
//        o.addMapper(m2);
//        boolean b = cex_harness(o);
//        Verifier.assume(b);
//        n.addMapper(m2);
//        assert (check(o, n));
//    }

//    public static void testAddingMaps() {
//        String n1 = genRandomString(0);
//        String n2 = genRandomString(1);
//        String n3 = genRandomString(2);
//        String n4 = genRandomString(3);
//        String n5 = genRandomString(4);
//        String n6 = genRandomString(5);
//        String n7 = genRandomString(6);
//        AnalyzerScope s1 = genRandomScope(n1);
//
//        Analyzer a1 = new Analyzer(n1, s1, null, Verifier.nondetInt());
//        Analyzer a2 = new Analyzer(n2, s1, null, Verifier.nondetInt());
//        Analyzer a3 = new Analyzer(n3, s1, null, Verifier.nondetInt());
//        Analyzer a4 = new Analyzer(n4, s1, null, Verifier.nondetInt());
//        Analyzer a5 = new Analyzer(n5, s1, null, Verifier.nondetInt());
//        Analyzer a6 = new Analyzer(n6, s1, null, Verifier.nondetInt());
//
//        MappedFieldType typ1 = genRandomMappedFieldType(n1, n2, Verifier.nondetBoolean(), a1, a2);
//        MappedFieldType typ2 = genRandomMappedFieldType(n3, n4, Verifier.nondetBoolean(), a3, a4);
//        MappedFieldType typ3 = genRandomMappedFieldType(n5, n6, Verifier.nondetBoolean(), a5, a6);
//
//
//        Mapper m1 = new Mapper(true, false, n1, typ1);
//        Mapper m2 = new Mapper(true, false, n2, typ2);
//        Mapper m3 = new Mapper(true, false, n3, typ3);
////        Mapper m1 = genRandomMapper(n1, n2, Verifier.nondetBoolean(), typ1, typ2, Verifier.nondetBoolean(), Verifier.nondetBoolean());
////        Mapper m2 = genRandomMapper(n3, n4, Verifier.nondetBoolean(), typ1, typ2, Verifier.nondetBoolean(), Verifier.nondetBoolean());
//        Map<String, Mapper> mapper = genRandomMappers(m1, Verifier.nondetBoolean());
//        Set<Mapper> mapperSet = genRandomMapperSet(m1, Verifier.nondetBoolean());
//        Map<String, Analyzer> indexAnalyzeMap = genRandomAnalyzerMap(Verifier.nondetBoolean(), n1, a1);
//        Map<String, Analyzer> searchAnalyzeMap = genRandomAnalyzerMap(Verifier.nondetBoolean(), n1, a2);
//        List<Mapper> mapperList = genRandomMapperList(m2, m3, Verifier.nondetBoolean(), Verifier.nondetBoolean());
//        FieldNameAnalyzer fa1 = new FieldNameAnalyzer(indexAnalyzeMap);
//        FieldNameAnalyzer fa2 = new FieldNameAnalyzer(searchAnalyzeMap);
//        DocumentFieldMappers o = new DocumentFieldMappers();
//        DocumentFieldMappersNew n = new DocumentFieldMappersNew(mapperSet, fa1, fa2);
//        o.REVAMP_DocumentFieldMappersCons(mapper);
//        Verifier.assume(check(o, n));
//        o.addingMaps(mapperList);
//        n.addingMaps(mapperList);
//        assert (check(o, n));
//    }

    public static boolean cex_harness(DocumentFieldMappers o) {
        DocumentFieldMappersNew n = nondetDocumentFieldMappersNew(2);
        return check(o, n);
    }


    public static boolean object_equals(Object o1, Object o2) {
        if (o1 == null) return o2 == null;
        if (o2 == null) return o1 == null;
        return o1.equals(o2);
    }

    public static boolean check(DocumentFieldMappers o, DocumentFieldMappersNew n) {
        if (o.fieldMappers == null || n.mappers == null
                || n.indexAnalyzer == null || n.searchAnalyzer == null) {
            return false;
        }
        int msize = n.mappers.size();
        if (o.fieldMappers.size() != msize)
            return false;
        if (n.indexAnalyzer.size() != msize || n.searchAnalyzer.size() != msize)
            return false;
        for (String name : o.fieldMappers) {
            Mapper m = o.fieldMappers.get(name);
            if (!n.mappers.contains(m))
                return false;
            if (!object_equals(n.indexAnalyzer.getAnalyzer(m.getFieldName()), m.getIndexAnalyzer()))
                return false;
            if (!object_equals(n.searchAnalyzer.getAnalyzer(m.getFieldName()), m.getSearchAnalyzer()))
                return false;

        }
        return true;
    }

    public static String genRandomString(int i) {
        if (i == 0) {
            return "a";
        } else if (i == 1) {
            return "b";
        } else if (i == 2) {
            return "c";
        } else if (i == 3) {
            return "d";
        } else if (i == 4) {
            return "e";
        } else if (i == 5) {
            return "f";
        } else if (i == 6) {
            return "g";
        } else if (i == 7) {
            return "h";
        } else {
            return "i";
        }
    }

    public static String nondetString(int i) {
        if (i == 0) {
            return "a";
        } else if (i == 1) {
            return "b";
        } else if (i == 2) {
            return "c";
        } else if (i == 3) {
            return "d";
        } else if (i == 4) {
            return "e";
        } else if (i == 5) {
            return "f";
        } else if (i == 6) {
            return "g";
        } else if (i == 7) {
            return "h";
        } else {
            return "i";
        }
    }

    public static AnalyzerScope genRandomScope(String n) {
        return new AnalyzerScope(n);
    }

    public static Analyzer genRandomAnalyzer(String name1, String name2, boolean b, AnalyzerScope scope, int positionIncrementGap) {
        if (b) {
            return new Analyzer(name1, scope, null, positionIncrementGap);
        }
        return new Analyzer(name2, scope, null, positionIncrementGap);
    }

    public static MappedFieldType genRandomMappedFieldType(String name1, String name2, boolean b,
                                                    Analyzer a1, Analyzer a2) {
        if (b) {
            return new MappedFieldType(name1, a1, a2);
        }
        return new MappedFieldType(name2, a2, a1);
    }

    public static List<Mapper> genRandomMapperList(Mapper m1, Mapper m2, boolean add1, boolean add2) {
        List<Mapper> m  = new List<>();
        if (add1) {
            m.add(m1);
        }
        if (add2) {
            m.add(m2);
        }
        return m;
    }

    public static Mapper genRandomMapper(String name1, String name2, boolean b, MappedFieldType typ1, MappedFieldType typ2, boolean isAlias, boolean isField) {
        if (b) {
            return new Mapper(isField, isAlias, name1, typ1);
        }
        return new Mapper(isField, isAlias, name2, typ2);
    }

    public static Map<String, Mapper> genRandomMappers(Mapper m, boolean add) {
        Map<String, Mapper> mapper = new Map<>();
        if (add) {
            mapper.put(m.name(), m);
        }
        return mapper;
    }

    public static Set<Mapper> genRandomMapperSet(Mapper m, boolean add) {
        Set<Mapper> mapper = new Set<>();
        if (add) {
            mapper.add(m);
        }
        return mapper;
    }

    public static Map<String, Analyzer> genRandomAnalyzerMap(boolean b, String name, Analyzer a) {
        Map<String, Analyzer> m = new Map<>();
        if (b) {
            m.put(name, a);
        }
        return m;
    }

    public static Map<String, Mapper> genRandomMappersFull(Mapper m1, Mapper m2, boolean add1, boolean add2) {
        Map<String, Mapper> mapper = new Map<>();
        if (add1) {
            mapper.put(m1.name(), m1);
        }
        if (add2) {
            mapper.put(m2.name(), m2);
        }
        return mapper;
    }

    public static Set<Mapper> genRandomMapperSetFull(Mapper m1, Mapper m2, boolean add1, boolean add2) {
        Set<Mapper> mapper = new Set<>();
        if (add1) {
            mapper.add(m1);
        }
        if (add2) {
            mapper.add(m2);
        }
        return mapper;
    }

    public static Map<String, Analyzer> genRandomAnalyzerMapFull(String name1, String name2, Analyzer a1, Analyzer a2, boolean add1, boolean add2) {
        Map<String, Analyzer> m = new Map<>();
        if (add1) {
            m.put(name1, a1);
        }
        if (add2) {
            m.put(name2, a2);
        }
        return m;
    }
}