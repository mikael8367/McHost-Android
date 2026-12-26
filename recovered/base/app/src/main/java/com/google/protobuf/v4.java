package com.google.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v4 extends w4 {
    @Override // com.google.protobuf.w4
    public final void c(long j, byte[] bArr, long j10, long j11) {
        this.f18623a.copyMemory((Object) null, j, bArr, x4.f18653f + j10, j11);
    }

    @Override // com.google.protobuf.w4
    public final void d(byte[] bArr, long j, long j10, long j11) {
        this.f18623a.copyMemory(bArr, x4.f18653f + j, (Object) null, j10, j11);
    }

    @Override // com.google.protobuf.w4
    public final boolean e(long j, Object obj) {
        return this.f18623a.getBoolean(obj, j);
    }

    @Override // com.google.protobuf.w4
    public final byte f(long j) {
        return this.f18623a.getByte(j);
    }

    @Override // com.google.protobuf.w4
    public final byte g(long j, Object obj) {
        return this.f18623a.getByte(obj, j);
    }

    @Override // com.google.protobuf.w4
    public final double h(long j, Object obj) {
        return this.f18623a.getDouble(obj, j);
    }

    @Override // com.google.protobuf.w4
    public final float i(long j, Object obj) {
        return this.f18623a.getFloat(obj, j);
    }

    @Override // com.google.protobuf.w4
    public final long k(long j) {
        return this.f18623a.getLong(j);
    }

    @Override // com.google.protobuf.w4
    public final void o(Object obj, long j, boolean z2) {
        this.f18623a.putBoolean(obj, j, z2);
    }

    @Override // com.google.protobuf.w4
    public final void p(byte b10, long j) {
        this.f18623a.putByte(j, b10);
    }

    @Override // com.google.protobuf.w4
    public final void q(Object obj, long j, byte b10) {
        this.f18623a.putByte(obj, j, b10);
    }

    @Override // com.google.protobuf.w4
    public final void r(Object obj, long j, double d10) {
        this.f18623a.putDouble(obj, j, d10);
    }

    @Override // com.google.protobuf.w4
    public final void s(Object obj, long j, float f10) {
        this.f18623a.putFloat(obj, j, f10);
    }

    @Override // com.google.protobuf.w4
    public final boolean w() {
        if (!super.w()) {
            return false;
        }
        try {
            Class<?> cls = this.f18623a.getClass();
            Class cls2 = Long.TYPE;
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th2) {
            x4.a(th2);
            return false;
        }
    }

    @Override // com.google.protobuf.w4
    public final boolean x() {
        Unsafe unsafe = this.f18623a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", java.lang.reflect.Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (x4.f() != null) {
                    try {
                        Class<?> cls3 = this.f18623a.getClass();
                        cls3.getMethod("getByte", cls2);
                        cls3.getMethod("putByte", cls2, Byte.TYPE);
                        cls3.getMethod("getInt", cls2);
                        cls3.getMethod("putInt", cls2, Integer.TYPE);
                        cls3.getMethod("getLong", cls2);
                        cls3.getMethod("putLong", cls2, cls2);
                        cls3.getMethod("copyMemory", cls2, cls2, cls2);
                        cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                        return true;
                    } catch (Throwable th2) {
                        x4.a(th2);
                        return false;
                    }
                }
            } catch (Throwable th3) {
                x4.a(th3);
            }
        }
        return false;
    }
}
