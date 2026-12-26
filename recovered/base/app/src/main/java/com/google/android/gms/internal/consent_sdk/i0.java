package com.google.android.gms.internal.consent_sdk;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i0 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f15969a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15971c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15970b = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15972d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15973e = Integer.MAX_VALUE;

    public i0(String str) {
        this.f15971c = str;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i4;
        int i10 = this.f15970b;
        if (i10 == 4) {
            throw new IllegalStateException();
        }
        int i11 = i10 - 1;
        String string = null;
        if (i10 == 0) {
            throw null;
        }
        if (i11 == 0) {
            return true;
        }
        if (i11 != 2) {
            this.f15970b = 4;
            int i12 = this.f15972d;
            while (true) {
                int length = this.f15972d;
                if (length == -1) {
                    this.f15970b = 3;
                    break;
                }
                String str = this.f15971c;
                int length2 = str.length();
                h0.d(length, length2);
                while (true) {
                    if (length >= length2) {
                        length = -1;
                        break;
                    }
                    if (str.charAt(length) == ',') {
                        break;
                    }
                    length++;
                }
                if (length == -1) {
                    length = str.length();
                    this.f15972d = -1;
                    i4 = -1;
                } else {
                    i4 = length + 1;
                    this.f15972d = i4;
                }
                if (i4 != i12) {
                    if (i12 < length) {
                        str.charAt(i12);
                    }
                    if (i12 < length) {
                        str.charAt(length - 1);
                    }
                    int i13 = this.f15973e;
                    if (i13 == 1) {
                        length = str.length();
                        this.f15972d = -1;
                        if (length > i12) {
                            str.charAt(length - 1);
                        }
                    } else {
                        this.f15973e = i13 - 1;
                    }
                    string = str.subSequence(i12, length).toString();
                    break;
                }
                int i14 = i4 + 1;
                this.f15972d = i14;
                if (i14 > str.length()) {
                    this.f15972d = -1;
                }
            }
            this.f15969a = string;
            if (this.f15970b != 3) {
                this.f15970b = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f15970b = 2;
        String str = this.f15969a;
        this.f15969a = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
