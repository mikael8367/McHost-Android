package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f18502a;

    static {
        int[] iArr = new int[WireFormat.FieldType.values().length];
        f18502a = iArr;
        try {
            iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f18502a[WireFormat.FieldType.FLOAT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f18502a[WireFormat.FieldType.INT64.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f18502a[WireFormat.FieldType.UINT64.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f18502a[WireFormat.FieldType.INT32.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f18502a[WireFormat.FieldType.FIXED64.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f18502a[WireFormat.FieldType.FIXED32.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f18502a[WireFormat.FieldType.BOOL.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f18502a[WireFormat.FieldType.UINT32.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f18502a[WireFormat.FieldType.SFIXED32.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f18502a[WireFormat.FieldType.SFIXED64.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            f18502a[WireFormat.FieldType.SINT32.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            f18502a[WireFormat.FieldType.SINT64.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            f18502a[WireFormat.FieldType.ENUM.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            f18502a[WireFormat.FieldType.BYTES.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            f18502a[WireFormat.FieldType.STRING.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            f18502a[WireFormat.FieldType.GROUP.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            f18502a[WireFormat.FieldType.MESSAGE.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
    }
}
