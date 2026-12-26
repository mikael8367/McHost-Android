package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.fatfrog.mchost.R;
import com.google.protobuf.CodedOutputStream;
import i.a;
import k9.e;
import l.j;
import l.k;
import l.q;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements q, AbsListView.SelectionBoundsAdjuster {
    public ImageView C;
    public ImageView D;
    public LinearLayout E;
    public final Drawable F;
    public final int G;
    public final Context H;
    public boolean I;
    public final Drawable J;
    public final boolean K;
    public LayoutInflater L;
    public boolean M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f1020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f1021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RadioButton f1022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f1023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CheckBox f1024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f1025f;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e eVarN = e.n(getContext(), attributeSet, a.f23523n, R.attr.listMenuViewStyle);
        this.F = eVarN.i(5);
        TypedArray typedArray = (TypedArray) eVarN.f25507c;
        this.G = typedArray.getResourceId(1, -1);
        this.I = typedArray.getBoolean(7, false);
        this.H = context;
        this.J = eVarN.i(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.K = typedArrayObtainStyledAttributes.hasValue(0);
        eVarN.q();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.L == null) {
            this.L = LayoutInflater.from(getContext());
        }
        return this.L;
    }

    private void setSubMenuArrowVisible(boolean z2) {
        ImageView imageView = this.C;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.D;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.D.getLayoutParams();
        rect.top = this.D.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    @Override // l.q
    public final void b(k kVar) {
        boolean z2;
        int i4;
        String string;
        boolean z8;
        this.f1020a = kVar;
        boolean zIsVisible = kVar.isVisible();
        j jVar = kVar.f26192n;
        setVisibility(zIsVisible ? 0 : 8);
        setTitle(kVar.f26184e);
        setCheckable(kVar.isCheckable());
        if (jVar.n()) {
            if ((jVar.m() ? kVar.j : kVar.f26187h) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        jVar.m();
        if (z2) {
            k kVar2 = this.f1020a;
            j jVar2 = kVar2.f26192n;
            if (jVar2.n()) {
                if ((jVar2.m() ? kVar2.j : kVar2.f26187h) != 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
            } else {
                z8 = false;
            }
            i4 = z8 ? 0 : 8;
        }
        if (i4 == 0) {
            TextView textView = this.f1025f;
            k kVar3 = this.f1020a;
            j jVar3 = kVar3.f26192n;
            Context context = jVar3.f26160a;
            char c10 = jVar3.m() ? kVar3.j : kVar3.f26187h;
            if (c10 == 0) {
                string = "";
            } else {
                Resources resources = context.getResources();
                StringBuilder sb2 = new StringBuilder();
                if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    sb2.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i10 = jVar3.m() ? kVar3.f26189k : kVar3.f26188i;
                k.a(i10, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label), sb2);
                k.a(i10, CodedOutputStream.DEFAULT_BUFFER_SIZE, resources.getString(R.string.abc_menu_ctrl_shortcut_label), sb2);
                k.a(i10, 2, resources.getString(R.string.abc_menu_alt_shortcut_label), sb2);
                k.a(i10, 1, resources.getString(R.string.abc_menu_shift_shortcut_label), sb2);
                k.a(i10, 4, resources.getString(R.string.abc_menu_sym_shortcut_label), sb2);
                k.a(i10, 8, resources.getString(R.string.abc_menu_function_shortcut_label), sb2);
                if (c10 == '\b') {
                    sb2.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                } else if (c10 == '\n') {
                    sb2.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                } else if (c10 != ' ') {
                    sb2.append(c10);
                } else {
                    sb2.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                }
                string = sb2.toString();
            }
            textView.setText(string);
        }
        if (this.f1025f.getVisibility() != i4) {
            this.f1025f.setVisibility(i4);
        }
        setIcon(kVar.getIcon());
        setEnabled(kVar.isEnabled());
        setSubMenuArrowVisible(kVar.hasSubMenu());
        setContentDescription(kVar.f26195q);
    }

    @Override // l.q
    public k getItemData() {
        return this.f1020a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.F);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f1023d = textView;
        int i4 = this.G;
        if (i4 != -1) {
            textView.setTextAppearance(this.H, i4);
        }
        this.f1025f = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.C = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.J);
        }
        this.D = (ImageView) findViewById(R.id.group_divider);
        this.E = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i4, int i10) {
        if (this.f1021b != null && this.I) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f1021b.getLayoutParams();
            int i11 = layoutParams.height;
            if (i11 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i11;
            }
        }
        super.onMeasure(i4, i10);
    }

    public void setCheckable(boolean z2) {
        CompoundButton compoundButton;
        View view;
        if (!z2 && this.f1022c == null && this.f1024e == null) {
            return;
        }
        if ((this.f1020a.f26202x & 4) != 0) {
            if (this.f1022c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f1022c = radioButton;
                LinearLayout linearLayout = this.E;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f1022c;
            view = this.f1024e;
        } else {
            if (this.f1024e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f1024e = checkBox;
                LinearLayout linearLayout2 = this.E;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f1024e;
            view = this.f1022c;
        }
        if (z2) {
            compoundButton.setChecked(this.f1020a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f1024e;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f1022c;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z2) {
        CompoundButton compoundButton;
        if ((this.f1020a.f26202x & 4) != 0) {
            if (this.f1022c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f1022c = radioButton;
                LinearLayout linearLayout = this.E;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f1022c;
        } else {
            if (this.f1024e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f1024e = checkBox;
                LinearLayout linearLayout2 = this.E;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f1024e;
        }
        compoundButton.setChecked(z2);
    }

    public void setForceShowIcon(boolean z2) {
        this.M = z2;
        this.I = z2;
    }

    public void setGroupDividerEnabled(boolean z2) {
        ImageView imageView = this.D;
        if (imageView != null) {
            imageView.setVisibility((this.K || !z2) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        j jVar = this.f1020a.f26192n;
        boolean z2 = this.M;
        if (z2 || this.I) {
            ImageView imageView = this.f1021b;
            if (imageView == null && drawable == null && !this.I) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f1021b = imageView2;
                LinearLayout linearLayout = this.E;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.I) {
                this.f1021b.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f1021b;
            if (!z2) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f1021b.getVisibility() != 0) {
                this.f1021b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f1023d.getVisibility() != 8) {
                this.f1023d.setVisibility(8);
            }
        } else {
            this.f1023d.setText(charSequence);
            if (this.f1023d.getVisibility() != 0) {
                this.f1023d.setVisibility(0);
            }
        }
    }
}
