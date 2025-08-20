public class FieldNameAnalyzer {

    private  Map<String, Analyzer> analyzers;

    public FieldNameAnalyzer() {
        this.analyzers = new Map<>();
    }

    public FieldNameAnalyzer(Map<String, Analyzer> analyzers) {
        this.analyzers = analyzers;
    }

    public Map<String, Analyzer> analyzers() {
        return analyzers;
    }

    public void put(String fieldName, Analyzer analyzer) {
        this.analyzers.put(fieldName, analyzer);
    }

    public Analyzer getAnalyzer(String field) {
        return analyzers.get(field);
    }

    public int size() { return analyzers.size();}

    protected Analyzer getWrappedAnalyzer(String fieldName) {
        Analyzer analyzer = analyzers.get(fieldName);
        if (analyzer != null) {
            return analyzer;
        }
        // Don't be lenient here and return the default analyzer
        // Fields need to be explicitly added
        return null;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof FieldNameAnalyzer)) return false;
        FieldNameAnalyzer other = (FieldNameAnalyzer) o;
        if (analyzers == null) return other.analyzers == null;
        return analyzers.equals(other.analyzers);
    }
}