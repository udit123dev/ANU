package com.anu;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.net.Uri;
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
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GoogleAuthProvider;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.ValueEventListener;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.text.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;

public class MainActivity extends AppCompatActivity {
	
	public final int REQ_CD_GOOGLEAUTH = 101;
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private String accountType = "";
	private HashMap<String, Object> m = new HashMap<>();
	private HashMap<String, Object> mm = new HashMap<>();
	FirebaseUser FirebaseUser;
	GoogleSignInAccount GoogleSignInAccount;
	AuthCredential AuthCredential;
	GoogleSignInOptions options;
	
	private ArrayList<HashMap<String, Object>> dataBase = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> uid = new ArrayList<>();
	
	private LinearLayout linear1;
	private LinearLayout linear14;
	private TextView textview1;
	private LinearLayout linear15;
	private LinearLayout linear_google;
	private ImageView imageview2;
	private TextView textview9;
	
	private TimerTask t;
	private Intent i = new Intent();
	private SharedPreferences sp;
	private DatabaseReference fdb = _firebase.getReference("users");
	private ChildEventListener _fdb_child_listener;
	private DatabaseReference pfdb = _firebase.getReference("pfdb");
	private ChildEventListener _pfdb_child_listener;
	private Calendar c = Calendar.getInstance();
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
	private GoogleSignInClient GoogleAuth;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.main);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic(_savedInstanceState);
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		linear14 = findViewById(R.id.linear14);
		textview1 = findViewById(R.id.textview1);
		linear15 = findViewById(R.id.linear15);
		linear_google = findViewById(R.id.linear_google);
		imageview2 = findViewById(R.id.imageview2);
		textview9 = findViewById(R.id.textview9);
		sp = getSharedPreferences("data", Activity.MODE_PRIVATE);
		fauth = FirebaseAuth.getInstance();
		
		linear_google.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				Intent signInIntent = GoogleAuth.getSignInIntent();
				
				startActivityForResult(signInIntent, REQ_CD_GOOGLEAUTH);
			}
		});
		
		_fdb_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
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
		
		_pfdb_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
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
		pfdb.addChildEventListener(_pfdb_child_listener);
		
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
		linear_google.setElevation((float)5);
		_TouchAnimation(linear_google);
		linear_google.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)100, (int)2, 0xFFFFFFFF, 0xFFFFFFFF));
		if ((FirebaseAuth.getInstance().getCurrentUser() != null)) {
			linear_google.setVisibility(View.INVISIBLE);
			t = new TimerTask() {
				@Override
				public void run() {
					runOnUiThread(new Runnable() {
						@Override
						public void run() {
							i.setClass(getApplicationContext(), HomeActivity.class);
							startActivity(i);
							finish();
						}
					});
				}
			};
			_timer.schedule(t, (int)(500));
		} else {
			GoogleSignInOptions options = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestIdToken("669964088060-iel6g4nfilgsk8uu04ucl30g22fni09e.apps.googleusercontent.com").requestEmail().build();
			GoogleAuth = GoogleSignIn.getClient(getApplicationContext(), options);
			fauth = FirebaseAuth.getInstance();
		}
	}
	
	@Override
	protected void onActivityResult(int _requestCode, int _resultCode, Intent _data) {
		super.onActivityResult(_requestCode, _resultCode, _data);
		
		switch (_requestCode) {
			case REQ_CD_GOOGLEAUTH:
			if (_resultCode == Activity.RESULT_OK) {
				Task<GoogleSignInAccount> _task = GoogleSignIn.getSignedInAccountFromIntent(_data);
				
				try {
					GoogleSignInAccount GoogleSignInAccount = _task.getResult(ApiException.class);
					_firebaseAuthWithGoogle(GoogleSignInAccount);
				} catch (Exception e) {
					SketchwareUtil.showMessage(getApplicationContext(), e.getMessage());
				}
			}
			else {
				SketchwareUtil.showMessage(getApplicationContext(), "Cancelled ");
			}
			break;
			default:
			break;
		}
	}
	
	public void _firebaseAuthWithGoogle(final GoogleSignInAccount _account) {
		AuthCredential AuthCredential = GoogleAuthProvider.getCredential(_account.getIdToken(), null);
		fauth.signInWithCredential(AuthCredential).addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
			
			@Override
			public void onComplete(@NonNull Task<AuthResult> task) {
				if (task.getResult().getAdditionalUserInfo().isNewUser()) {
					_onCreateSuccess("");
				} else {
					_onLoginSuccess();
				}
			}
		});
	}
	
	
	public void _onCreateSuccess(final String _type) {
		c = Calendar.getInstance();
		FirebaseUser = fauth.getCurrentUser();
		m = new HashMap<>();
		m.put("name", FirebaseUser.getDisplayName());
		m.put("email", FirebaseUser.getEmail());
		m.put("image", FirebaseUser.getPhotoUrl().toString());
		m.put("number", FirebaseUser.getPhoneNumber());
		m.put("pid", FirebaseUser.getProviderId());
		m.put("uid", (FirebaseAuth.getInstance().getCurrentUser() != null ? FirebaseAuth.getInstance().getCurrentUser().getUid() : ""));
		m.put("id", String.valueOf((long)(c.getTimeInMillis())));
		m.put("did", _uniqueID());
		m.put("status", "Avilable");
		m.put("isOnline", true);
		
	}
	
	
	public void _onLoginSuccess() {
		/*
✦✦✦  ✦✦✦
fdb.addListenerForSingleValueEvent(new ValueEventListener() {
    @Override
    public void onDataChange(DataSnapshot _dataSnapshot) {
        uid = new ArrayList<>();
        try {
            GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
            for (DataSnapshot _data : _dataSnapshot.getChildren()) {
                HashMap<String, Object> _map = _data.getValue(_ind);
                String _keyvalue = (FirebaseAuth.getInstance().getCurrentUser() != null ? FirebaseAuth.getInstance().getCurrentUser().getUid() : "");
                if (_keyvalue.isEmpty()) {
                    if (_map.containsKey("uid")) {
                        uid.add(_map);
                    }
                } else {
                    if (_keyvalue.equals(_map.get("uid").toString())) {
                        uid.add(_map);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (uid.size() == 0) {
FirebaseAuth.getInstance().signOut();
SketchwareUtil.showMessage(getApplicationContext(), "Somthing Went Wrong ");
} else {
if (uid.size() == 1) {
sp.edit().putString("name", uid.get((int)0).get("name").toString()).commit();
sp.edit().putString("email", uid.get((int)0).get("email").toString()).commit();
sp.edit().putString("image", uid.get((int)0).get("image").toString()).commit();
if (sp.contains("number")) {
sp.edit().putString("number", uid.get((int)0).get("number").toString()).commit();
}
i.setClass(getApplicationContext(), HomeActivity.class);
startActivity(i);
finish();
}
}
    }

    @Override
    public void onCancelled(DatabaseError _databaseError) {
    }
});

*/
		c = Calendar.getInstance();
		FirebaseUser = fauth.getCurrentUser();
		SketchwareUtil.showMessage(getApplicationContext(), "Welcome Back ");
		sp.edit().putString("name", FirebaseUser.getDisplayName()).commit();
		sp.edit().putString("number", FirebaseUser.getPhoneNumber()).commit();
		sp.edit().putString("email", FirebaseUser.getEmail()).commit();
		sp.edit().putString("image", FirebaseUser.getPhotoUrl().toString()).commit();
		i.setClass(getApplicationContext(), HomeActivity.class);
		startActivity(i);
		finish();
	}
	
	
	public String _uniqueID() {
		String device = android.os.Build.DEVICE;
		String model = android.os.Build.MODEL;
		String product = android.os.Build.PRODUCT;
		String manufacturer = android.os.Build.MANUFACTURER;
		String brand = android.os.Build.BRAND;
		String board = android.os.Build.BOARD;
		String display = android.os.Build.DISPLAY;
		String host = android.os.Build.HOST;
		String ids = android.os.Build.ID;
		String serial = android.os.Build.SERIAL; // Android 9 se pehle ke versions par ye accessible ho sakta hai
		String androidId = android.provider.Settings.Secure.getString(getContentResolver(), android.provider.Settings.Secure.ANDROID_ID);
		
		// Sabhi fields ko concatenate karenge ek unique string banane ke liye
		String body = device + model + product + manufacturer + brand + board + display + host + ids + serial + androidId;
		
		// Saare non-numeric characters ko replace karke ek numeric string generate karenge
		String number = body.replaceAll("\\D+", "");
		return (number);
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