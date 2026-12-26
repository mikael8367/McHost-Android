package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z5 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17853b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a6 f17854c;

    public /* synthetic */ z5(a6 a6Var, int i4) {
        this.f17852a = i4;
        this.f17854c = a6Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f17852a) {
            case 0:
                return this.f17853b < this.f17854c.f17044a.length();
            default:
                return this.f17853b < this.f17854c.f17044a.length();
        }
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        switch (this.f17852a) {
            case 0:
                String str = this.f17854c.f17044a;
                int i4 = this.f17853b;
                if (i4 >= str.length()) {
                    throw new NoSuchElementException();
                }
                this.f17853b = i4 + 1;
                return new a6(String.valueOf(i4));
            default:
                a6 a6Var = this.f17854c;
                String str2 = a6Var.f17044a;
                int i10 = this.f17853b;
                if (i10 >= str2.length()) {
                    throw new NoSuchElementException();
                }
                this.f17853b = i10 + 1;
                return new a6(String.valueOf(a6Var.f17044a.charAt(i10)));
        }
    }
}
