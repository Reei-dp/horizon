
package android.app;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public abstract class FragmentTransaction {

@Deprecated
public FragmentTransaction() { throw new RuntimeException("Stub!"); }

@Deprecated
public abstract android.app.FragmentTransaction add(android.app.Fragment fragment, java.lang.String tag);

@Deprecated
public abstract android.app.FragmentTransaction add(int containerViewId, android.app.Fragment fragment);

@Deprecated
public abstract android.app.FragmentTransaction add(int containerViewId, android.app.Fragment fragment, java.lang.String tag);

@Deprecated
public abstract android.app.FragmentTransaction addSharedElement(android.view.View sharedElement, java.lang.String name);

@Deprecated
public abstract android.app.FragmentTransaction addToBackStack(@android.annotation.Nullable java.lang.String name);

@Deprecated
public abstract android.app.FragmentTransaction attach(android.app.Fragment fragment);

@Deprecated
public abstract int commit();

@Deprecated
public abstract int commitAllowingStateLoss();

@Deprecated
public abstract void commitNow();

@Deprecated
public abstract void commitNowAllowingStateLoss();

@Deprecated
public abstract android.app.FragmentTransaction detach(android.app.Fragment fragment);

@Deprecated
public abstract android.app.FragmentTransaction disallowAddToBackStack();

@Deprecated
public abstract android.app.FragmentTransaction hide(android.app.Fragment fragment);

@Deprecated
public abstract boolean isAddToBackStackAllowed();

@Deprecated
public abstract boolean isEmpty();

@Deprecated
public abstract android.app.FragmentTransaction remove(android.app.Fragment fragment);

@Deprecated
public abstract android.app.FragmentTransaction replace(int containerViewId, android.app.Fragment fragment);

@Deprecated
public abstract android.app.FragmentTransaction replace(int containerViewId, android.app.Fragment fragment, java.lang.String tag);

@Deprecated
public abstract android.app.FragmentTransaction runOnCommit(java.lang.Runnable runnable);

@Deprecated
public abstract android.app.FragmentTransaction setBreadCrumbShortTitle(int res);

@Deprecated
public abstract android.app.FragmentTransaction setBreadCrumbShortTitle(java.lang.CharSequence text);

@Deprecated
public abstract android.app.FragmentTransaction setBreadCrumbTitle(int res);

@Deprecated
public abstract android.app.FragmentTransaction setBreadCrumbTitle(java.lang.CharSequence text);

@Deprecated
public abstract android.app.FragmentTransaction setCustomAnimations(int enter, int exit);

@Deprecated
public abstract android.app.FragmentTransaction setCustomAnimations(int enter, int exit, int popEnter, int popExit);

@Deprecated
public abstract android.app.FragmentTransaction setPrimaryNavigationFragment(android.app.Fragment fragment);

@Deprecated
public abstract android.app.FragmentTransaction setReorderingAllowed(boolean reorderingAllowed);

@Deprecated
public abstract android.app.FragmentTransaction setTransition(int transit);

@Deprecated
public abstract android.app.FragmentTransaction setTransitionStyle(int styleRes);

@Deprecated
public abstract android.app.FragmentTransaction show(android.app.Fragment fragment);

@Deprecated public static final int TRANSIT_ENTER_MASK = 4096; // 0x1000

@Deprecated public static final int TRANSIT_EXIT_MASK = 8192; // 0x2000

@Deprecated public static final int TRANSIT_FRAGMENT_CLOSE = 8194; // 0x2002

@Deprecated public static final int TRANSIT_FRAGMENT_FADE = 4099; // 0x1003

@Deprecated public static final int TRANSIT_FRAGMENT_OPEN = 4097; // 0x1001

@Deprecated public static final int TRANSIT_NONE = 0; // 0x0

@Deprecated public static final int TRANSIT_UNSET = -1; // 0xffffffff
}

