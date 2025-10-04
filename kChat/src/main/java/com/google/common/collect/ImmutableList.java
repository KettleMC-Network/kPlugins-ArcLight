package com.google.common.collect;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ImmutableList {
    private ImmutableList() {}

    @SafeVarargs
    public static <T> List<T> of(T... elements) {
        List<T> list = new ArrayList<>();
        if (elements != null) {
            Collections.addAll(list, elements);
        }
        return Collections.unmodifiableList(list);
    }

    public static <T> List<T> of() {
        return Collections.emptyList();
    }
}
