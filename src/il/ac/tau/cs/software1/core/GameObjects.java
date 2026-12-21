package il.ac.tau.cs.software1.core;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/*
 * Static helper methods that work on lists of game objects
 * (in the same way that java.util.Collections works on collections).
 */
public class GameObjects {

	// Returns a new list with all the objects of the given list that are instances of the
	// given type, in the same order. If there are no such objects, the new list is empty.
	public static <T extends GameObject> List<T> findAll(List<? extends GameObject> objects, Class<T> type) {
		return objects.stream()
				.filter(o -> type.isInstance(o))
				.map(o -> type.cast(o))
				.collect(Collectors.toCollection(ArrayList::new));
	}
}
