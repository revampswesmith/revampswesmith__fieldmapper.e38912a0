public class MappedFieldType {
    private String name;
    private int boost;
    // TODO: remove this docvalues flag and use docValuesType
    private boolean docValues;
    private Analyzer indexAnalyzer;
    private Analyzer searchAnalyzer;
    private Object nullValue;
    private String nullValueAsString; // for sending null value to _all field
    private boolean eagerGlobalOrdinals;

    public MappedFieldType(String name, Analyzer indexAnalyzer, Analyzer searchAnalyzer) {
        this.name = name;
        this.indexAnalyzer = indexAnalyzer;
        this.searchAnalyzer = searchAnalyzer;
    }

    public String name() {
        return this.name;
    }

    public Analyzer getIndexAnalyzer() {
        return this.indexAnalyzer;
    }

    public Analyzer getSearchAnalyzer() {
        return this.searchAnalyzer;
    }

    public boolean equalsObj(Object o1, Object o2) {
        if (o1 == null) return o2 == null;
        if (o2 == null) return o1 == null;
        if (o1 == o2) return true;
        return o1.equals(o2);
    }
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof MappedFieldType)) return false;
        MappedFieldType other_ft = (MappedFieldType) o;
        if (other_ft == this) return true;
        boolean val_eq = other_ft.docValues == docValues
                && other_ft.boost == boost
                && other_ft.name.equals(name)
                && nullValue == other_ft.nullValue
                && equalsObj(indexAnalyzer, other_ft.indexAnalyzer)
                && equalsObj(searchAnalyzer, other_ft.searchAnalyzer)
                && equalsObj(nullValueAsString, other_ft.nullValueAsString)
                && eagerGlobalOrdinals == other_ft.eagerGlobalOrdinals;
        return val_eq;
    }
}