package t1;

import android.view.View;
import android.view.translation.ViewTranslationCallback;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l implements ViewTranslationCallback {
    public final boolean onClearTranslation(View view) {
        kg.a aVar;
        kotlin.jvm.internal.m.d(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        e0 e0Var = ((s) view).I;
        e0Var.f32565l0 = 1;
        Iterator it = e0Var.o().values().iterator();
        while (it.hasNext()) {
            LinkedHashMap linkedHashMap = ((z1) it.next()).f32758a.f36429d.f36422a;
            Object obj = linkedHashMap.get(y1.q.f36461w);
            if (obj == null) {
                obj = null;
            }
            if (obj != null) {
                Object obj2 = linkedHashMap.get(y1.i.f36407k);
                y1.a aVar2 = (y1.a) (obj2 != null ? obj2 : null);
                if (aVar2 != null && (aVar = (kg.a) aVar2.f36388b) != null) {
                }
            }
        }
        return true;
    }

    public final boolean onHideTranslation(View view) {
        kg.c cVar;
        kotlin.jvm.internal.m.d(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        e0 e0Var = ((s) view).I;
        e0Var.f32565l0 = 1;
        Iterator it = e0Var.o().values().iterator();
        while (it.hasNext()) {
            LinkedHashMap linkedHashMap = ((z1) it.next()).f32758a.f36429d.f36422a;
            Object obj = linkedHashMap.get(y1.q.f36461w);
            if (obj == null) {
                obj = null;
            }
            if (kotlin.jvm.internal.m.a(obj, Boolean.TRUE)) {
                Object obj2 = linkedHashMap.get(y1.i.j);
                y1.a aVar = (y1.a) (obj2 != null ? obj2 : null);
                if (aVar != null && (cVar = (kg.c) aVar.f36388b) != null) {
                }
            }
        }
        return true;
    }

    public final boolean onShowTranslation(View view) {
        kg.c cVar;
        kotlin.jvm.internal.m.d(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        e0 e0Var = ((s) view).I;
        e0Var.f32565l0 = 2;
        Iterator it = e0Var.o().values().iterator();
        while (it.hasNext()) {
            LinkedHashMap linkedHashMap = ((z1) it.next()).f32758a.f36429d.f36422a;
            Object obj = linkedHashMap.get(y1.q.f36461w);
            if (obj == null) {
                obj = null;
            }
            if (kotlin.jvm.internal.m.a(obj, Boolean.FALSE)) {
                Object obj2 = linkedHashMap.get(y1.i.j);
                y1.a aVar = (y1.a) (obj2 != null ? obj2 : null);
                if (aVar != null && (cVar = (kg.c) aVar.f36388b) != null) {
                }
            }
        }
        return true;
    }
}
