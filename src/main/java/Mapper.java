public class Mapper {
    private boolean isField;
    private boolean isAlias;
    private String name;

    public MappedFieldType fieldType;


    public Mapper(boolean isField, boolean isAlias, String name, MappedFieldType typ) {
        this.isField = isField;
        this.isAlias = isAlias;
        this.name = name;
        this.fieldType = typ;
    }

    public void setFieldType(MappedFieldType typ) {
        this.fieldType = typ;
    }

    public MappedFieldType fieldType() {
        return this.fieldType;
    }

    public Analyzer getIndexAnalyzer() {
        return fieldType.getIndexAnalyzer();
    }

    public Analyzer getSearchAnalyzer() {
        return fieldType.getSearchAnalyzer();
    }

    public String getFieldName() {
        return fieldType.name();
    }

    public boolean isField() {
        return this.isField;
    }

    public String name() {
        return this.name;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Mapper)) {
            return false;
        }
        Mapper other = (Mapper) o;
        return other.isField == isField && other.isAlias == isAlias
                && other.name.equals(name) && other.fieldType.equals(fieldType);
    }
}