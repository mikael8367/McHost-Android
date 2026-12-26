package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface lb0 {
    void a();

    void b(View view, Map map, Map map2, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener);

    void c(View view);

    JSONObject d(View view, Map map, Map map2, ImageView.ScaleType scaleType);

    void e(Bundle bundle);

    void f(v7.l1 l1Var);

    int g();

    void h(View view, View view2, Map map, Map map2, boolean z2, ImageView.ScaleType scaleType);

    void i();

    void j(View view);

    JSONObject l(View view, Map map, Map map2, ImageView.ScaleType scaleType);

    void m(View view, View view2, Map map, Map map2, boolean z2, ImageView.ScaleType scaleType, int i4);

    void n(Bundle bundle);

    void o(v7.j1 j1Var);

    boolean p();

    void q(View view, Map map, Map map2, ImageView.ScaleType scaleType);

    void r(cp cpVar);

    void s();

    void t(View view, Map map, Map map2, ImageView.ScaleType scaleType);

    boolean u(Bundle bundle);

    void v(View view, MotionEvent motionEvent);

    void zzd(String str);

    void zzg();

    boolean zzh();

    void zzn();
}
