package com.example;


public class CustomHashMap<K,V> {
    private final int capacity = 16;
    private final float loadFactor = 0.75f;
    private int size = 0;
    private Entry<K,V>[] buckets;
    private V nullKeyValue = null;
    private boolean hasNullKey = false;

    public CustomHashMap() {
        buckets = new Entry[capacity];
    }

    static class Entry<K,V> {
        final K key;
        V value;
        final int hash;
        Entry<K,V> next;

        Entry(int hash, K key, V value, Entry<K,V> next) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    public void put(K key, V value) {
        if (key == null) {
            if (!hasNullKey) size++;
            nullKeyValue = value;
            hasNullKey = true;
            return;
        }

        int hash = key.hashCode();
        int index = hash % capacity;
        if (index < 0) index = -index;
        Entry<K,V> head = buckets[index];

        Entry<K,V> current = head;
        while (current != null) {
            if (current.hash == hash && current.key.equals(key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }

        Entry<K,V> newEntry = new Entry<>(hash,key,value,head);
        buckets[index] = newEntry;
        size++;
    }

    public V get(K key) {
        if (key == null) {
            return hasNullKey ? nullKeyValue : null;
        }

        int hash = key.hashCode();
        int index = hash % capacity;
        if (index < 0) index = -index;

        Entry<K,V> current =  buckets[index];
        while (current != null) {
            if (current.hash == hash && current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }

        return null;
    }

    public void remove(K key) {
        if (key == null) {
            if (hasNullKey) {
                hasNullKey = false;
                nullKeyValue = null;
                size--;
            }
            return;
        }

        int hash = key.hashCode();
        int index = hash % capacity;
        if (index < 0) index = -index;

        Entry<K,V> current =  buckets[index];
        Entry<K, V> prev = null;

        while (current != null) {
            if (current.hash == hash && current.key.equals(key)) {
                if (prev == null) {
                    buckets[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return;
            }
            prev = current;
            current = current.next;
        }
    }

    public int size() {
        return size;
    }

}
