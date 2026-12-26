package io.gitlab.jfronny.libjf.mainhttp.impl.util;

import it.unimi.dsi.fastutil.chars.Char2ObjectArrayMap;
import it.unimi.dsi.fastutil.chars.Char2ObjectMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: base.apk:mchost-compat/reviewed-mainhttp-317.jar:io/gitlab/jfronny/libjf/mainhttp/impl/util/Trie.class */
public class Trie<T> {
    public final Char2ObjectMap<Trie<T>> next = new Char2ObjectArrayMap();
    public T content;

    public void add(Map<String, T> next) {
        next.forEach(this::add);
    }

    public void add(String key, T value) {
        if (!key.isEmpty()) {
            ((Trie) this.next.computeIfAbsent(key.charAt(0), k10 -> {
                return new Trie();
            })).add(key.substring(1), value);
        } else {
            this.content = value;
        }
    }

    public static <T> Trie<T> of(Map<String, T> source) {
        Trie<T> root = new Trie<>();
        root.add(source);
        return root;
    }

    public static Trie<String> of(List<String> source) {
        return of((Map) source.stream().collect(Collectors.toMap(Function.identity(), Function.identity())));
    }
}
