package ue;

import com.google.android.gms.common.api.internal.j0;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import gf.c3;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f33420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f33421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f33422c = this;

    public a(f fVar, b bVar) {
        this.f33420a = fVar;
        this.f33421b = bVar;
    }

    @Override // dagger.hilt.android.internal.managers.FragmentComponentManager.FragmentComponentBuilderEntryPoint
    public final FragmentComponentBuilder fragmentComponentBuilder() {
        we.m mVar = new we.m();
        mVar.f35031a = this.f33420a;
        mVar.f35032b = this.f33421b;
        mVar.f35033c = this.f33422c;
        return mVar;
    }

    @Override // dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories.ActivityEntryPoint
    public final DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
        return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new h(this.f33420a, this.f33421b));
    }

    @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ActivityCreatorEntryPoint
    public final ViewModelComponentBuilder getViewModelComponentBuilder() {
        return new h(this.f33420a, this.f33421b);
    }

    @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ActivityCreatorEntryPoint
    public final Map getViewModelKeys() {
        ea.z.d(12, "expectedSize");
        j0 j0Var = new j0(12);
        int i4 = lf.x.P;
        Boolean bool = Boolean.TRUE;
        j0Var.o("lf.j", bool);
        int i10 = c3.H;
        j0Var.o("gf.i", bool);
        int i11 = af.c.D;
        j0Var.o("af.n2", bool);
        int i12 = c3.H;
        j0Var.o("gf.l", bool);
        int i13 = bf.a.P;
        j0Var.o("bf.l0", bool);
        int i14 = c3.H;
        j0Var.o("gf.u", bool);
        int i15 = bf.a.P;
        j0Var.o("bf.p3", bool);
        int i16 = c3.H;
        j0Var.o("gf.v", bool);
        int i17 = c3.H;
        j0Var.o("gf.z", bool);
        int i18 = c3.H;
        j0Var.o("gf.l2", bool);
        int i19 = ef.a.f20900v;
        j0Var.o("ef.z1", bool);
        int i20 = c3.H;
        j0Var.o("gf.h3", bool);
        return new sf.b(j0Var.d(true));
    }

    @Override // dagger.hilt.android.internal.managers.ViewComponentManager.ViewComponentBuilderEntryPoint
    public final ViewComponentBuilder viewComponentBuilder() {
        return new e3.o();
    }
}
