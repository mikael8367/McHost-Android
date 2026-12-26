package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final la.s f17643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final la.s f17644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final UUID f17645c;

    public sf(la.s sVar, la.s sVar2, UUID uuid) {
        this.f17643a = sVar;
        this.f17644b = sVar2;
        this.f17645c = uuid;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sf)) {
            return false;
        }
        sf sfVar = (sf) obj;
        return this.f17643a.equals(sfVar.f17643a) && this.f17644b.equals(sfVar.f17644b) && this.f17645c.equals(sfVar.f17645c);
    }

    public final int hashCode() {
        return ((((((this.f17643a.hashCode() ^ 1000003) * 1000003) ^ this.f17644b.hashCode()) * 1000003) ^ this.f17645c.hashCode()) * 1000003) ^ ((int) (-4294967296L));
    }

    public final String toString() {
        return TextUtils.join(" -> ", this.f17643a);
    }
}
