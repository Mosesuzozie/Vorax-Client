package com.vorax.util;
public class Animation {
    private float value, target; private final float speed;
    public Animation(float initial, float speed) { value = target = initial; this.speed = speed; }
    public void setTarget(float t) { target = t; }
    public void update() { value += (target - value) * speed; if (Math.abs(target - value) < 0.001f) value = target; }
    public float get() { return value; }
}
