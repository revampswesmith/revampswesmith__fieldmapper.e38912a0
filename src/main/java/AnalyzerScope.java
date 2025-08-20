public class AnalyzerScope {
    String name;

    public AnalyzerScope(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof AnalyzerScope)) return false;
        AnalyzerScope other_scope = (AnalyzerScope) other;
        return other_scope.name == null ? name == null : other_scope.name.equals(name);
    }
}