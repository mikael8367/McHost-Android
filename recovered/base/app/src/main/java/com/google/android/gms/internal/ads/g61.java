package com.google.android.gms.internal.ads;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g61 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j61 f8198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j61 f8200f;

    public g61(j61 j61Var, char c10) {
        Objects.requireNonNull(j61Var);
        this.f8198d = j61Var;
        this.f8195a = j61Var.f9296e;
        this.f8196b = j61Var.isEmpty() ? -1 : 0;
        this.f8197c = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8196b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object i61Var;
        j61 j61Var = this.f8198d;
        if (j61Var.f9296e != this.f8195a) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f8196b;
        this.f8197c = i4;
        switch (this.f8199e) {
            case 0:
                i61Var = this.f8200f.c()[i4];
                break;
            case 1:
                i61Var = new i61(this.f8200f, i4);
                break;
            default:
                i61Var = this.f8200f.d()[i4];
                break;
        }
        int i10 = this.f8196b + 1;
        if (i10 >= j61Var.f9297f) {
            i10 = -1;
        }
        this.f8196b = i10;
        return i61Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        j61 j61Var = this.f8198d;
        if (j61Var.f9296e != this.f8195a) {
            throw new ConcurrentModificationException();
        }
        iz.P("no calls to next() since the last call to remove()", this.f8197c >= 0);
        this.f8195a += 32;
        j61Var.remove(j61Var.c()[this.f8197c]);
        this.f8196b--;
        this.f8197c = -1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g61(j61 j61Var, int i4) {
        this(j61Var, (char) 0);
        this.f8199e = i4;
        switch (i4) {
            case 1:
                Objects.requireNonNull(j61Var);
                this.f8200f = j61Var;
                this(j61Var, (char) 0);
                break;
            case 2:
                Objects.requireNonNull(j61Var);
                this.f8200f = j61Var;
                this(j61Var, (char) 0);
                break;
            default:
                Objects.requireNonNull(j61Var);
                this.f8200f = j61Var;
                break;
        }
    }
}
