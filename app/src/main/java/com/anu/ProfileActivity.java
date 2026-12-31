package com.anu;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.SharedPreferences;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.os.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.ValueEventListener;
import de.hdodenhof.circleimageview.*;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.HashMap;
import java.util.regex.*;
import org.json.*;

public class ProfileActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private String uid = "";
	
	private LinearLayout linear1;
	private CircleImageView circleimageview1;
	private LinearLayout linear2;
	private LinearLayout linear4;
	private LinearLayout linear3;
	private TextView textview_name;
	private ImageView imageview1;
	private TextView textview4;
	private TextView textview_uid;
	
	private FirebaseAuth fauth;
	private OnCompleteListener<AuthResult> _fauth_create_user_listener;
	private OnCompleteListener<AuthResult> _fauth_sign_in_listener;
	private OnCompleteListener<Void> _fauth_reset_password_listener;
	private OnCompleteListener<Void> fauth_updateEmailListener;
	private OnCompleteListener<Void> fauth_updatePasswordListener;
	private OnCompleteListener<Void> fauth_emailVerificationSentListener;
	private OnCompleteListener<Void> fauth_deleteUserListener;
	private OnCompleteListener<Void> fauth_updateProfileListener;
	private OnCompleteListener<AuthResult> fauth_phoneAuthListener;
	private OnCompleteListener<AuthResult> fauth_googleSignInListener;
	private DatabaseReference fdb = _firebase.getReference("users");
	private ChildEventListener _fdb_child_listener;
	private SharedPreferences sp;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.profile);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic(_savedInstanceState);
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		circleimageview1 = findViewById(R.id.circleimageview1);
		linear2 = findViewById(R.id.linear2);
		linear4 = findViewById(R.id.linear4);
		linear3 = findViewById(R.id.linear3);
		textview_name = findViewById(R.id.textview_name);
		imageview1 = findViewById(R.id.imageview1);
		textview4 = findViewById(R.id.textview4);
		textview_uid = findViewById(R.id.textview_uid);
		fauth = FirebaseAuth.getInstance();
		sp = getSharedPreferences("data", Activity.MODE_PRIVATE);
		
		linear3.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", textview_uid.getText().toString()));
				SketchwareUtil.showMessage(getApplicationContext(), textview_uid.getText().toString());
			}
		});
		
		_fdb_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals(uid)) {
					if (_childValue.containsKey("name")) {
						textview_name.setText(_childValue.get("name").toString());
					}
					if (_childValue.containsKey("number")) {
						imageview1.setVisibility(View.VISIBLE);
					}
					if (_childValue.containsKey("uid")) {
						textview_uid.setText(_childValue.get("uid").toString());
					}
					if (_childValue.containsKey("image")) {
						Glide.with(getApplicationContext()).load(Uri.parse(_childValue.get("image").toString())).into(circleimageview1);
					}
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		fdb.addChildEventListener(_fdb_child_listener);
		
		fauth_updateEmailListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		fauth_updatePasswordListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		fauth_emailVerificationSentListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		fauth_deleteUserListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		fauth_phoneAuthListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		fauth_updateProfileListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		fauth_googleSignInListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		_fauth_create_user_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_fauth_sign_in_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_fauth_reset_password_listener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				
			}
		};
	}
	
	private void initializeLogic(Bundle _savedInstanceState) {
		imageview1.setVisibility(View.GONE);
		linear3.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)10, (int)2, 0xFF03A9F4, 0xFFE1F5FE));
		linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)10, (int)2, 0xFF4FC3F7, 0xFFB3E5FC));
		_TouchAnimation(linear3);
		if (getIntent().hasExtra("uid")) {
			uid = getIntent().getStringExtra("uid");
		} else {
			textview_name.setText(sp.getString("name", ""));
			textview_uid.setText((FirebaseAuth.getInstance().getCurrentUser() != null ? FirebaseAuth.getInstance().getCurrentUser().getUid() : ""));
			Glide.with(getApplicationContext()).load(Uri.parse(sp.getString("image", ""))).into(circleimageview1);
			uid = (FirebaseAuth.getInstance().getCurrentUser() != null ? FirebaseAuth.getInstance().getCurrentUser().getUid() : "");
		}
		_convertToBottomSheet();
	}
	
	public void _convertToBottomSheet() {
	}
	private androidx.coordinatorlayout.widget.CoordinatorLayout mCoordinatorLayout;
	@Override
	public void finish(){
		com.google.android.material.bottomsheet.BottomSheetBehavior.from(mCoordinatorLayout.getChildAt(0)).setState(com.google.android.material.bottomsheet.BottomSheetBehavior.STATE_COLLAPSED);
	}
	private void superFinish(){
		super.finish();
	}
	@Override
	public void setContentView(int layId){
		if(mCoordinatorLayout == null){
			overridePendingTransition(0,0);
			mCoordinatorLayout = new androidx.coordinatorlayout.widget.CoordinatorLayout(this);
			makeActivityTransparent();
			mCoordinatorLayout.setBackgroundColor(0x80000000);
			mCoordinatorLayout.setOnClickListener(new View.OnClickListener(){
				@Override
				public void onClick (View v){
					finish();
				}
			});
		}
		mCoordinatorLayout.removeAllViews();
		androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams params = new androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,ViewGroup.LayoutParams.WRAP_CONTENT);
		final com.google.android.material.bottomsheet.BottomSheetBehavior behavior = new com.google.android.material.bottomsheet.BottomSheetBehavior();
		params.setBehavior(behavior);
		behavior.setBottomSheetCallback(new com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback(){
			@Override
			public void onSlide(View bottomSheet, float slideOffset){
				
			}
			@Override
			public void onStateChanged(View bottomSheet, int newState){
				if(newState == com.google.android.material.bottomsheet.BottomSheetBehavior.STATE_COLLAPSED){
					superFinish();
					overridePendingTransition(0,0);
				}
			}
		});
		View inflated = getLayoutInflater().inflate(layId,null);	
		mCoordinatorLayout.addView(inflated,params);
		
		if(mCoordinatorLayout.getParent()!= null)((ViewGroup)mCoordinatorLayout.getParent()).removeView(mCoordinatorLayout);
		setContentView(mCoordinatorLayout);
		inflated.post(new Runnable(){
			@Override
			public void run() {
				behavior.setState(com.google.android.material.bottomsheet.BottomSheetBehavior.STATE_EXPANDED);
			}});
		
	}
	
	private void makeActivityTransparent(){
		getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
		try {
			java.lang.reflect.Method getActivityOptions = Activity.class.getDeclaredMethod("getActivityOptions"); 
			getActivityOptions.setAccessible(true);
			Object options = getActivityOptions.invoke(this);
			Class<?>[] classes = Activity.class.getDeclaredClasses();
			Class<?> translucentConversionListenerClazz = null;
			for (Class clazz : classes) { 
				if (clazz.getSimpleName().contains("TranslucentConversionListener")) { 
					translucentConversionListenerClazz = clazz;
				} 
			} 
			java.lang.reflect.Method convertToTranslucent = Activity.class.getDeclaredMethod("convertToTranslucent", translucentConversionListenerClazz, ActivityOptions.class); 
			convertToTranslucent.setAccessible(true); 
			convertToTranslucent.invoke(this, null, options); 
		} catch (Throwable t) {
		}
	}
	
	{
	}
	
	
	public void _click_effect(final View _view, final String _c) {
		_view.setBackground(Drawables.getSelectableDrawableFor(Color.parseColor(_c)));
		_view.setClickable(true);
		
	}
	
	public static class Drawables {
		public static android.graphics.drawable.Drawable getSelectableDrawableFor(int color) {
			if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) {
				android.graphics.drawable.StateListDrawable stateListDrawable = new android.graphics.drawable.StateListDrawable();
				stateListDrawable.addState(
				new int[]{android.R.attr.state_pressed},
				new android.graphics.drawable.ColorDrawable(Color.parseColor("#ffffff"))
				);
				stateListDrawable.addState(
				new int[]{android.R.attr.state_focused},
				new android.graphics.drawable.ColorDrawable(Color.parseColor("#00ffffff"))
				);
				stateListDrawable.addState(
				new int[]{},
				new android.graphics.drawable.ColorDrawable(Color.parseColor("#00ffffff"))
				);
				return stateListDrawable;
			} else {
				android.content.res.ColorStateList pressedColor = android.content.res.ColorStateList.valueOf(color);
				android.graphics.drawable.ColorDrawable defaultColor = new android.graphics.drawable.ColorDrawable(Color.parseColor("#00ffffff"));
				
				android.graphics.drawable.Drawable rippleColor = getRippleColor(color);
				return new android.graphics.drawable.RippleDrawable(
				pressedColor,
				defaultColor,
				rippleColor
				);
			}
		}
		
		private static android.graphics.drawable.Drawable getRippleColor(int color) {
			float[] outerRadii = new float[8];
			Arrays.fill(outerRadii, 0);
			android.graphics.drawable.shapes.RoundRectShape r = new android.graphics.drawable.shapes.RoundRectShape(outerRadii, null, null);
			
			android.graphics.drawable.ShapeDrawable shapeDrawable = new 
			android.graphics.drawable.ShapeDrawable(r);
			shapeDrawable.getPaint().setColor(color);
			return shapeDrawable;
		}
		
		private static int lightenOrDarken(int color, double fraction) {
			if (canLighten(color, fraction)) {
				return lighten(color, fraction);
			} else {
				return darken(color, fraction);
			}
		}
		
		private static int lighten(int color, double fraction) {
			int red = Color.red(color);
			int green = Color.green(color);
			int blue = Color.blue(color);
			red = lightenColor(red, fraction);
			green = lightenColor(green, fraction);
			blue = lightenColor(blue, fraction);
			int alpha = Color.alpha(color);
			return Color.argb(alpha, red, green, blue);
		}
		
		private static int darken(int color, double fraction) {
			int red = Color.red(color);
			int green = Color.green(color);
			int blue = Color.blue(color);
			red = darkenColor(red, fraction);
			green = darkenColor(green, fraction);
			blue = darkenColor(blue, fraction);
			int alpha = Color.alpha(color);
			
			return Color.argb(alpha, red, green, blue);
		}
		
		private static boolean canLighten(int color, double fraction) {
			int red = Color.red(color);
			int green = Color.green(color);
			int blue = Color.blue(color);
			return canLightenComponent(red, fraction)
			&& canLightenComponent(green, fraction)
			&& canLightenComponent(blue, fraction);
		}
		
		private static boolean canLightenComponent(int colorComponent, double fraction) {
			int red = Color.red(colorComponent);
			int green = Color.green(colorComponent);
			int blue = Color.blue(colorComponent);
			return red + (red * fraction) < 255
			&& green + (green * fraction) < 255
			&& blue + (blue * fraction) < 255;
		}
		
		private static int darkenColor(int color, double fraction) {
			return (int) Math.max(color - (color * fraction), 0);
		}
		
		private static int lightenColor(int color, double fraction) {
			return (int) Math.min(color + (color * fraction), 255);
		}
	}
	public static class CircleDrawables {
		public static android.graphics.drawable.Drawable getSelectableDrawableFor(int color) {
			if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) {
				android.graphics.drawable.StateListDrawable stateListDrawable = new android.graphics.drawable.StateListDrawable();
				stateListDrawable.addState(
				new int[]{android.R.attr.state_pressed},
				new android.graphics.drawable.ColorDrawable(Color.parseColor("#ffffff"))
				);
				stateListDrawable.addState(
				new int[]{android.R.attr.state_focused},
				new android.graphics.drawable.ColorDrawable(Color.parseColor("#00ffffff"))
				);
				stateListDrawable.addState(
				new int[]{},
				new android.graphics.drawable.ColorDrawable(Color.parseColor("#00ffffff"))
				);
				return stateListDrawable;
			} else {
				android.content.res.ColorStateList pressedColor = android.content.res.ColorStateList.valueOf(color);
				android.graphics.drawable.ColorDrawable defaultColor = new android.graphics.drawable.ColorDrawable(Color.parseColor("#00ffffff"));
				
				android.graphics.drawable.Drawable rippleColor = getRippleColor(color);
				return new android.graphics.drawable.RippleDrawable(
				pressedColor,
				defaultColor,
				rippleColor
				);
			}
		}
		
		private static android.graphics.drawable.Drawable getRippleColor(int color) {
			float[] outerRadii = new float[180];
			Arrays.fill(outerRadii, 80);
			android.graphics.drawable.shapes.RoundRectShape r = new android.graphics.drawable.shapes.RoundRectShape(outerRadii, null, null);
			
			android.graphics.drawable.ShapeDrawable shapeDrawable = new 
			android.graphics.drawable.ShapeDrawable(r);
			shapeDrawable.getPaint().setColor(color);
			return shapeDrawable;
		}
		
		private static int lightenOrDarken(int color, double fraction) {
			if (canLighten(color, fraction)) {
				return lighten(color, fraction);
			} else {
				return darken(color, fraction);
			}
		}
		
		private static int lighten(int color, double fraction) {
			int red = Color.red(color);
			int green = Color.green(color);
			int blue = Color.blue(color);
			red = lightenColor(red, fraction);
			green = lightenColor(green, fraction);
			blue = lightenColor(blue, fraction);
			int alpha = Color.alpha(color);
			return Color.argb(alpha, red, green, blue);
		}
		
		private static int darken(int color, double fraction) {
			int red = Color.red(color);
			int green = Color.green(color);
			int blue = Color.blue(color);
			red = darkenColor(red, fraction);
			green = darkenColor(green, fraction);
			blue = darkenColor(blue, fraction);
			int alpha = Color.alpha(color);
			
			return Color.argb(alpha, red, green, blue);
		}
		
		private static boolean canLighten(int color, double fraction) {
			int red = Color.red(color);
			int green = Color.green(color);
			int blue = Color.blue(color);
			return canLightenComponent(red, fraction)
			&& canLightenComponent(green, fraction)
			&& canLightenComponent(blue, fraction);
		}
		
		private static boolean canLightenComponent(int colorComponent, double fraction) {
			int red = Color.red(colorComponent);
			int green = Color.green(colorComponent);
			int blue = Color.blue(colorComponent);
			return red + (red * fraction) < 255
			&& green + (green * fraction) < 255
			&& blue + (blue * fraction) < 255;
		}
		
		private static int darkenColor(int color, double fraction) {
			return (int) Math.max(color - (color * fraction), 0);
		}
		
		private static int lightenColor(int color, double fraction) {
			return (int) Math.min(color + (color * fraction), 255);
		}
	}
	
	public void drawableclass() {
	}
	
	
	public void _TouchAnimation(final View _view) {
		_view.setOnTouchListener(new View.OnTouchListener(){
			@Override
			public boolean onTouch(View _view, MotionEvent _motionEvent){
				switch (_motionEvent.getAction()) {
					case MotionEvent.ACTION_DOWN: // On touch down
					ScaleAnimation shrink = new ScaleAnimation(
					1f, 0.9f, // X-axis scale: 100% to 90%
					1f, 0.9f, // Y-axis scale: 100% to 90%
					Animation.RELATIVE_TO_SELF, 0.5f,
					Animation.RELATIVE_TO_SELF, 0.5f
					);
					shrink.setDuration(150); // Animation duration
					shrink.setFillAfter(true); // Lock the final size
					_view.startAnimation(shrink); // Start shrinking animation
					break;
					
					case MotionEvent.ACTION_UP: // On touch release
					case MotionEvent.ACTION_CANCEL: // If touch is canceled
					ScaleAnimation restore = new ScaleAnimation(
					0.9f, 1f, // X-axis scale: 90% to 100%
					0.9f, 1f, // Y-axis scale: 90% to 100%
					Animation.RELATIVE_TO_SELF, 0.5f,
					Animation.RELATIVE_TO_SELF, 0.5f
					);
					restore.setDuration(150); // Animation duration
					restore.setFillAfter(true); // Lock the final size
					_view.startAnimation(restore); // Start restoring animation
					break;
				}
				return false;
				// Block me true rhta he mene pr isme false krna h taki touch work krne ke bad click bhi work kre
			}
		});
	}
	
	
	@Deprecated
	public void showMessage(String _s) {
		Toast.makeText(getApplicationContext(), _s, Toast.LENGTH_SHORT).show();
	}
	
	@Deprecated
	public int getLocationX(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[0];
	}
	
	@Deprecated
	public int getLocationY(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[1];
	}
	
	@Deprecated
	public int getRandom(int _min, int _max) {
		Random random = new Random();
		return random.nextInt(_max - _min + 1) + _min;
	}
	
	@Deprecated
	public ArrayList<Double> getCheckedItemPositionsToArray(ListView _list) {
		ArrayList<Double> _result = new ArrayList<Double>();
		SparseBooleanArray _arr = _list.getCheckedItemPositions();
		for (int _iIdx = 0; _iIdx < _arr.size(); _iIdx++) {
			if (_arr.valueAt(_iIdx))
			_result.add((double)_arr.keyAt(_iIdx));
		}
		return _result;
	}
	
	@Deprecated
	public float getDip(int _input) {
		return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, _input, getResources().getDisplayMetrics());
	}
	
	@Deprecated
	public int getDisplayWidthPixels() {
		return getResources().getDisplayMetrics().widthPixels;
	}
	
	@Deprecated
	public int getDisplayHeightPixels() {
		return getResources().getDisplayMetrics().heightPixels;
	}
}