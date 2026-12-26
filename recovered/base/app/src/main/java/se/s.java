package se;

import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f32150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f32151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f32152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f32153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f32154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Intent f32155g;

    public s(String str, String str2, byte[] bArr, Integer num, String str3, String str4, Intent intent) {
        this.f32149a = str;
        this.f32150b = str2;
        this.f32151c = bArr;
        this.f32152d = num;
        this.f32153e = str3;
        this.f32154f = str4;
        this.f32155g = intent;
    }

    public final String toString() {
        byte[] bArr = this.f32151c;
        return "Format: " + this.f32150b + "\nContents: " + this.f32149a + "\nRaw bytes: (" + (bArr == null ? 0 : bArr.length) + " bytes)\nOrientation: " + this.f32152d + "\nEC level: " + this.f32153e + "\nBarcode image: " + this.f32154f + "\nOriginal intent: " + this.f32155g + '\n';
    }
}
