package towerdefense.filters;

import java.util.*;

/**
 * The "tools" used by the filters have been defined; other methods could be implemented later.
 */
public abstract class FiltersTools {
    
    /**
     * Filters inherit from this "toolbox". 
     * Therefore, it's not necessary to be able to create an instance of this class.
     */
    private FiltersTools(){};

    /**
     * Applying a filter to a list of objects
     * @param <T> the type of these items
     * @param items the list of elements that we will pass through the filter
     * @param filter the filter used to sort these elements
     * @return the list of items meeting the filter conditions
     */
    public static <T> List<T> applyFilters(List<T> items, Filter<T> filter){
        List<T> acceptedItems = new ArrayList<>();
        for(T item: items){
            if(filter.matches(item)){
                acceptedItems.add(item);
            }
        }
        return acceptedItems;

    }

    /**
     * Applying a list of filters to a list of objects
     * @param <T> the type of these items
     * @param items the list of elements that we will pass through the filters
     * @param filters the list of filters used to sort these elements
     * @return the list of items meeting the filter conditions
     */
    public static <T> List<T> applyFiltersList(List<T> items, List<Filter<T>> filters){
        List<T> acceptedItems = new ArrayList<>();
        boolean isMatching = true;
        for(T item: items){
            int i = 0;
            
            while(i < filters.size() && isMatching){
                Filter<T> filter = filters.get(i);
                isMatching = filter.matches(item);
            }

            if(isMatching){
                acceptedItems.add(item);
            }
        }
        return acceptedItems;
    }

    
}
