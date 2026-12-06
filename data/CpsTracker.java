package com.vorax.data;
import java.util.ArrayDeque; import java.util.Deque;
public final class CpsTracker {
    private static final Deque<Long> LEFT = new ArrayDeque<>(); private static final Deque<Long> RIGHT = new ArrayDeque<>();
    public static void onClick(int button) {
        long now = System.currentTimeMillis(); Deque<Long> q = button == 1 ? RIGHT : button == 0 ? LEFT : null;
        if (q == null) return; q.addLast(now); while (!q.isEmpty() && now - q.peekFirst() > 1000) q.pollFirst();
    }
    public static int cps(boolean right) {
        long now = System.currentTimeMillis(); Deque<Long> q = right ? RIGHT : LEFT;
        while (!q.isEmpty() && now - q.peekFirst() > 1000) q.pollFirst(); return q.size();
    }
}
