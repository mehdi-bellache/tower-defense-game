package towerdefense.filters;

/**
 * Defines the "behavior" of a filter for all types
 */
public interface Filter<T> {

    /**
     * Returns <code>True</code> if the item meets the filter condition(s), returns <code>False</code> otherwise
     * @param item the item to check
     * @return true if the item meets the filter condition(s), false otherwise
     */
    boolean matches(T item);
}
