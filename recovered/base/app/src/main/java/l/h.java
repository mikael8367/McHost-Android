package l;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f26153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26154b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f26155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f26156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LayoutInflater f26157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f26158f;

    public h(j jVar, LayoutInflater layoutInflater, boolean z2, int i4) {
        this.f26156d = z2;
        this.f26157e = layoutInflater;
        this.f26153a = jVar;
        this.f26158f = i4;
        a();
    }

    public final void a() {
        j jVar = this.f26153a;
        k kVar = jVar.f26178t;
        if (kVar != null) {
            jVar.i();
            ArrayList arrayList = jVar.j;
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                if (((k) arrayList.get(i4)) == kVar) {
                    this.f26154b = i4;
                    return;
                }
            }
        }
        this.f26154b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final k getItem(int i4) {
        ArrayList arrayListK;
        boolean z2 = this.f26156d;
        j jVar = this.f26153a;
        if (z2) {
            jVar.i();
            arrayListK = jVar.j;
        } else {
            arrayListK = jVar.k();
        }
        int i10 = this.f26154b;
        if (i10 >= 0 && i4 >= i10) {
            i4++;
        }
        return (k) arrayListK.get(i4);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListK;
        boolean z2 = this.f26156d;
        j jVar = this.f26153a;
        if (z2) {
            jVar.i();
            arrayListK = jVar.j;
        } else {
            arrayListK = jVar.k();
        }
        return this.f26154b < 0 ? arrayListK.size() : arrayListK.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i4) {
        return i4;
    }

    @Override // android.widget.Adapter
    public final View getView(int i4, View view, ViewGroup viewGroup) {
        boolean z2 = false;
        if (view == null) {
            view = this.f26157e.inflate(this.f26158f, viewGroup, false);
        }
        int i10 = getItem(i4).f26181b;
        int i11 = i4 - 1;
        int i12 = i11 >= 0 ? getItem(i11).f26181b : i10;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f26153a.l() && i10 != i12) {
            z2 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z2);
        q qVar = (q) view;
        if (this.f26155c) {
            listMenuItemView.setForceShowIcon(true);
        }
        qVar.b(getItem(i4));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
