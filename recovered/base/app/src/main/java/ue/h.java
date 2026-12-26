package ue;

import androidx.lifecycle.q0;
import cf.j3;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.components.ViewModelComponent;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements ViewModelComponentBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f33470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f33471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q0 f33472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewModelLifecycle f33473d;

    public h(f fVar, b bVar) {
        this.f33470a = fVar;
        this.f33471b = bVar;
    }

    @Override // dagger.hilt.android.internal.builders.ViewModelComponentBuilder
    public final ViewModelComponent build() {
        j3.d(this.f33472c, q0.class);
        j3.d(this.f33473d, ViewModelLifecycle.class);
        return new j(this.f33470a, this.f33471b, this.f33472c);
    }

    @Override // dagger.hilt.android.internal.builders.ViewModelComponentBuilder
    public final ViewModelComponentBuilder savedStateHandle(q0 q0Var) {
        q0Var.getClass();
        this.f33472c = q0Var;
        return this;
    }

    @Override // dagger.hilt.android.internal.builders.ViewModelComponentBuilder
    public final ViewModelComponentBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
        viewModelLifecycle.getClass();
        this.f33473d = viewModelLifecycle;
        return this;
    }
}
