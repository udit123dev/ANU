package com.anu;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.ClipData;
import android.content.ClipboardManager;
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
import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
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
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;

public class ChatActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private HashMap<String, Object> m = new HashMap<>();
	private String other_uid = "";
	private String key = "";
	private HashMap<String, Object> inchat = new HashMap<>();
	private HashMap<String, Object> status = new HashMap<>();
	private String chat_id = "";
	private String mass_id = "";
	private HashMap<String, Object> mm = new HashMap<>();
	private HashMap<String, Object> send = new HashMap<>();
	
	private ArrayList<HashMap<String, Object>> listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> otherUID = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> status_list = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> other_uid_data = new ArrayList<>();
	
	private CardView cardview1;
	private ListView listview1;
	private CardView cardview2;
	private LinearLayout linear1;
	private ImageView imageview1;
	private CircleImageView circleimageview1;
	private LinearLayout linear3;
	private TextView textview_name;
	private TextView textview_status;
	private LinearLayout linear2;
	private ImageView imageview2;
	private EditText edittext1;
	private ImageView imageview3;
	
	private Calendar t = Calendar.getInstance();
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
	private DatabaseReference chat = _firebase.getReference("chat");
	private ChildEventListener _chat_child_listener;
	private SharedPreferences sp;
	private DatabaseReference fdb = _firebase.getReference("users");
	private ChildEventListener _fdb_child_listener;
	private DatabaseReference chat1 = _firebase.getReference("chat1");
	private ChildEventListener _chat1_child_listener;
	private Intent i = new Intent();
	private RequestNetwork net;
	private RequestNetwork.RequestListener _net_request_listener;
	private TimerTask tt;
	private Calendar current = Calendar.getInstance();
	private Calendar c = Calendar.getInstance();
	private DatabaseReference pfdb = _firebase.getReference("pfdb");
	private ChildEventListener _pfdb_child_listener;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.chat);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic(_savedInstanceState);
	}
	
	private void initialize(Bundle _savedInstanceState) {
		cardview1 = findViewById(R.id.cardview1);
		listview1 = findViewById(R.id.listview1);
		cardview2 = findViewById(R.id.cardview2);
		linear1 = findViewById(R.id.linear1);
		imageview1 = findViewById(R.id.imageview1);
		circleimageview1 = findViewById(R.id.circleimageview1);
		linear3 = findViewById(R.id.linear3);
		textview_name = findViewById(R.id.textview_name);
		textview_status = findViewById(R.id.textview_status);
		linear2 = findViewById(R.id.linear2);
		imageview2 = findViewById(R.id.imageview2);
		edittext1 = findViewById(R.id.edittext1);
		imageview3 = findViewById(R.id.imageview3);
		fauth = FirebaseAuth.getInstance();
		sp = getSharedPreferences("data", Activity.MODE_PRIVATE);
		net = new RequestNetwork(this);
		
		imageview1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				finish();
			}
		});
		
		circleimageview1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				
			}
		});
		
		linear3.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				i.setClass(getApplicationContext(), ProfileActivity.class);
				i.putExtra("uid", other_uid);
				startActivity(i);
			}
		});
		
		imageview2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				SketchwareUtil.showMessage(getApplicationContext(), "Sooner");
			}
		});
		
		edittext1.addTextChangedListener(new TextWatcher() {
			@Override
			public void onTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				final String _charSeq = _param1.toString();
				try {
					if (0 < _charSeq.trim().length()) {
						m.clear();
						mm.clear();
						t = Calendar.getInstance();
						m = new HashMap<>();
						m.put("massage", _charSeq.trim().concat("..."));
						m.put("id", String.valueOf((long)(t.getTimeInMillis())));
						m.put("from", (FirebaseAuth.getInstance().getCurrentUser() != null ? FirebaseAuth.getInstance().getCurrentUser().getUid() : ""));
						m.put("type", "massage");
						m.put("to", other_uid);
						m.put("chat_id", chat_id);
						m.put("key", mass_id);
						chat1.child(mass_id).updateChildren(m);
						mm = new HashMap<>();
						mm.put("lastMassage", edittext1.getText().toString());
						mm.put("id", String.valueOf((long)(t.getTimeInMillis())));
						mm.put("totalMassage", String.valueOf((long)(listmap.size())));
						chat.child(chat_id).updateChildren(mm);
					} else {
						if (0 == _charSeq.trim().length()) {
							chat1.child(mass_id).removeValue();
						}
					}
				} catch (Exception e) {
					((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", e.getMessage()));
					SketchwareUtil.showMessage(getApplicationContext(), e.getMessage());
				}
			}
			
			@Override
			public void beforeTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				
			}
			
			@Override
			public void afterTextChanged(Editable _param1) {
				
			}
		});
		
		imageview3.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				try {
					if (0 < edittext1.getText().toString().trim().length()) {
						m.clear();
						mm.clear();
						t = Calendar.getInstance();
						m = new HashMap<>();
						m.put("massage", edittext1.getText().toString());
						m.put("id", String.valueOf((long)(t.getTimeInMillis())));
						m.put("from", (FirebaseAuth.getInstance().getCurrentUser() != null ? FirebaseAuth.getInstance().getCurrentUser().getUid() : ""));
						m.put("type", "massage");
						m.put("to", other_uid);
						m.put("chat_id", chat_id);
						m.put("key", mass_id);
						chat1.child(mass_id).updateChildren(m);
						mm = new HashMap<>();
						mm.put("lastMassage", edittext1.getText().toString());
						mm.put("id", String.valueOf((long)(t.getTimeInMillis())));
						mm.put("totalMassage", String.valueOf((long)(listmap.size())));
						chat.child(chat_id).updateChildren(mm);
						mass_id = chat1.push().getKey();
						edittext1.setText("");
					}
				} catch (Exception e) {
					((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", e.getMessage()));
					SketchwareUtil.showMessage(getApplicationContext(), e.getMessage());
				}
			}
		});
		
		_chat_child_listener = new ChildEventListener() {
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
		chat.addChildEventListener(_chat_child_listener);
		
		_fdb_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals(other_uid)) {
					if (_childValue.containsKey("name")) {
						textview_name.setText(_childValue.get("name").toString());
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
				_getStatus(other_uid);
				if (other_uid.isEmpty()) {
					SketchwareUtil.showMessage(getApplicationContext(), "empty");
				} else {
					if (_childKey.equals(other_uid)) {
						if (_childValue.containsKey("name")) {
							textview_name.setText(_childValue.get("name").toString());
						}
						if (_childValue.containsKey("image")) {
							Glide.with(getApplicationContext()).load(Uri.parse(_childValue.get("image").toString())).into(circleimageview1);
						}
					}
				}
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
		
		_chat1_child_listener = new ChildEventListener() {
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
				_LoadData();
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				_LoadData();
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		chat1.addChildEventListener(_chat1_child_listener);
		
		_net_request_listener = new RequestNetwork.RequestListener() {
			@Override
			public void onResponse(String _param1, String _param2, HashMap<String, Object> _param3) {
				final String _tag = _param1;
				final String _response = _param2;
				final HashMap<String, Object> _responseHeaders = _param3;
				
			}
			
			@Override
			public void onErrorResponse(String _param1, String _param2) {
				final String _tag = _param1;
				final String _message = _param2;
				
			}
		};
		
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
				_getStatus(other_uid);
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
		if (Build.VERSION.SDK_INT > Build.VERSION_CODES.KITKAT) {
			final Window window = ChatActivity.this.getWindow();
			window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
			window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
			window.setStatusBarColor(0xFFFFFFFF);
		}
		mass_id = chat1.push().getKey();
		try {
			cardview1.setCardElevation((float)5);
			cardview1.setRadius((float)0);
			cardview2.setCardElevation((float)2);
			cardview2.setRadius((float)50);
			chat_id = getIntent().getStringExtra("chat_id");
			chat1.removeEventListener(_chat1_child_listener);
			chat1 = _firebase.getReference("chat/".concat(chat_id.concat("/massage")));
			chat1.addChildEventListener(_chat1_child_listener);
			chat.addListenerForSingleValueEvent(new ValueEventListener() {
				@Override
				public void onDataChange(DataSnapshot _dataSnapshot) {
					otherUID = new ArrayList<>();
					try {
						GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
						for (DataSnapshot _data : _dataSnapshot.getChildren()) {
							HashMap<String, Object> _map = _data.getValue(_ind);
							if (_map != null && _map.containsValue(chat_id)){
								if (_map != null && _map.containsValue((FirebaseAuth.getInstance().getCurrentUser() != null ? FirebaseAuth.getInstance().getCurrentUser().getUid() : ""))){
									otherUID.add(_map);
								}
								
							}
							
						}
					} catch (Exception e) {
						e.printStackTrace();
					}
					if (otherUID.size() == 1) {
						other_uid = otherUID.get((int)0).get("uid1").toString().equals((FirebaseAuth.getInstance().getCurrentUser() != null ? FirebaseAuth.getInstance().getCurrentUser().getUid() : "")) ? otherUID.get((int)0).get("uid2").toString() : otherUID.get((int)0).get("uid1").toString();
						_getStatus(other_uid);
						_getOtherData(other_uid);
					}
				}
				@Override
				public void onCancelled(DatabaseError _databaseError) {
				}
			});
			_LoadData();
		} catch (Exception e) {
			SketchwareUtil.showMessage(getApplicationContext(), e.getMessage());
		}
	}
	
	@Override
	public void onResume() {
		super.onResume();
		_sendStatus(pfdb, current, tt, chat_id);
		_sendStatusLive(chat_id);
	}
	
	@Override
	public void onPause() {
		super.onPause();
		tt.cancel();
		current = Calendar.getInstance();
		_sendStatusLive(String.valueOf((long)(current.getTimeInMillis())));
	}
	public String _TimeBlind(final Calendar _c, final String _value) {
		_c.setTimeInMillis((long)(Double.parseDouble(_value)));
		return (new SimpleDateFormat("dd-MM, HH:mm").format(_c.getTime()));
	}
	
	
	public void _LoadData() {
		chat1.addListenerForSingleValueEvent(new ValueEventListener() {
			@Override
			public void onDataChange(DataSnapshot _dataSnapshot) {
				listmap = new ArrayList<>();
				try {
					GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
					for (DataSnapshot _data : _dataSnapshot.getChildren()) {
						HashMap<String, Object> _map = _data.getValue(_ind);
						listmap.add(_map);
					}
				} catch (Exception _e) {
					_e.printStackTrace();
				}
				if (0 < listmap.size()) {
					listview1.setAdapter(new Listview1Adapter(listmap));
					((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
					listview1.setStackFromBottom(true);
					_SortMap(listmap, "id", true, true);
				}
			}
			@Override
			public void onCancelled(DatabaseError _databaseError) {
			}
		});
	}
	
	
	public void _SortMap(final ArrayList<HashMap<String, Object>> _listMap, final String _key, final boolean _isNumber, final boolean _Ascending) {
		final Object _keyObject = _key;
		Collections.sort(_listMap, new Comparator<HashMap<String, Object>>() {
			public int compare(HashMap<String, Object> _compareMap1, HashMap<String, Object> _compareMap2) {
				Comparable<Object> value1 = (Comparable<Object>) _compareMap1.get(_keyObject);
				Comparable<Object> value2 = (Comparable<Object>) _compareMap2.get(_keyObject);
				
				if (_isNumber) {
					long longValue1 = Long.parseLong(value1.toString());
					long longValue2 = Long.parseLong(value2.toString());
					
					int result = Long.compare(longValue1, longValue2);
					return _Ascending ? result : -result;
				} else {
					int result = value1.toString().compareTo(value2.toString());
					return _Ascending ? result : -result;
				}
			}
		});
		
	}
	
	
	public String _time(final String _id) {
		current = Calendar.getInstance();
		c.setTimeInMillis((long)(Double.parseDouble(_id)));
		if (new SimpleDateFormat("dd-MM").format(current.getTime()).equals(new SimpleDateFormat("dd-MM").format(c.getTime()))) {
			return (new SimpleDateFormat("HH:mm").format(c.getTime()));
		} else {
			return (new SimpleDateFormat("dd-MM, HH:mm").format(c.getTime()));
		}
	}
	
	
	public void _getStatus(final String _uid) {
		pfdb.addListenerForSingleValueEvent(new ValueEventListener() {
			@Override
			public void onDataChange(DataSnapshot _dataSnapshot) {
				status_list = new ArrayList<>();
				try {
					GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
					for (DataSnapshot _data : _dataSnapshot.getChildren()) {
						HashMap<String, Object> _map = _data.getValue(_ind);
						String _keyvalue = _uid;
						if (_keyvalue.isEmpty()) {
							if (_map.containsKey("uid")) {
								status_list.add(_map);
							}
						} else {
							if (_keyvalue.equals(_map.get("uid").toString())) {
								status_list.add(_map);
							}
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
				if (status_list.get((int)0).containsKey("status")) {
					// (0-9)  "^[\\d]+$"
					// aAtozZ and 0to9 "^[a-zA-Z0-9]+$"
					// firebase key. ^[a-zA-Z0-9_-]+$
					if (status_list.get((int)0).containsKey("status_last")) {
						if (_time(String.valueOf((long)(current.getTimeInMillis()))).equals(_time(status_list.get((int)0).get("status_last").toString()))) {
							if (status_list.get((int)0).get("status").toString().length() == 13) {
								textview_status.setText("Last Seen ".concat(_time(status_list.get((int)0).get("status").toString())));
							} else {
								if (13 < status_list.get((int)0).get("status").toString().length()) {
									if (status_list.get((int)0).get("status").toString().equals(chat_id)) {
										textview_status.setText("in Chat");
									} else {
										textview_status.setText("in Other Chat");
									}
								} else {
									textview_status.setText(status_list.get((int)0).get("status").toString());
								}
							}
						} else {
							textview_status.setText("Last Seen ".concat(_time(status_list.get((int)0).get("status_last").toString())));
						}
					}
				}
			}
			
			@Override
			public void onCancelled(DatabaseError _databaseError) {
			}
		});
		
		current = Calendar.getInstance();
	}
	
	
	public void _getOtherData(final String _uid) {
		if (_uid.isEmpty()) {
			SketchwareUtil.showMessage(getApplicationContext(), "empty");
		} else {
			fdb.addListenerForSingleValueEvent(new ValueEventListener() {
				@Override
				public void onDataChange(DataSnapshot _dataSnapshot) {
					other_uid_data = new ArrayList<>();
					try {
						GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
						for (DataSnapshot _data : _dataSnapshot.getChildren()) {
							HashMap<String, Object> _map = _data.getValue(_ind);
							String _keyvalue = _uid;
							if (_keyvalue.isEmpty()) {
								if (_map.containsKey("uid")) {
									other_uid_data.add(_map);
								}
							} else {
								if (_keyvalue.equals(_map.get("uid").toString())) {
									other_uid_data.add(_map);
								}
							}
						}
					} catch (Exception e) {
						e.printStackTrace();
					}
					if (0 < other_uid_data.size()) {
						if (other_uid_data.get((int)0).containsKey("name")) {
							textview_name.setText(other_uid_data.get((int)0).get("name").toString());
						}
						if (other_uid_data.get((int)0).containsKey("image")) {
							Glide.with(getApplicationContext()).load(Uri.parse(other_uid_data.get((int)0).get("image").toString())).into(circleimageview1);
						}
					}
				}
				
				@Override
				public void onCancelled(DatabaseError _databaseError) {
				}
			});
			
		}
	}
	
	
	public void _sendStatus(final DatabaseReference _fdb, final Calendar _c, final TimerTask _t, final String _chat_id) {
		tt = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						current = Calendar.getInstance();
						status = new HashMap<>();
						status.put("status_last", String.valueOf((long)(current.getTimeInMillis())));
						_fdb.child((FirebaseAuth.getInstance().getCurrentUser() != null ? FirebaseAuth.getInstance().getCurrentUser().getUid() : "")).updateChildren(status);
						status.clear();
					}
				});
			}
		};
		_timer.scheduleAtFixedRate(tt, (int)(0), (int)(1000));
	}
	
	
	public void _sendStatusLive(final String _s) {
		status = new HashMap<>();
		status.put("status", _s);
		pfdb.child((FirebaseAuth.getInstance().getCurrentUser() != null ? FirebaseAuth.getInstance().getCurrentUser().getUid() : "")).updateChildren(status);
		status.clear();
	}
	
	public class Listview1Adapter extends BaseAdapter {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Listview1Adapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public int getCount() {
			return _data.size();
		}
		
		@Override
		public HashMap<String, Object> getItem(int _index) {
			return _data.get(_index);
		}
		
		@Override
		public long getItemId(int _index) {
			return _index;
		}
		
		@Override
		public View getView(final int _position, View _v, ViewGroup _container) {
			LayoutInflater _inflater = getLayoutInflater();
			View _view = _v;
			if (_view == null) {
				_view = _inflater.inflate(R.layout.massage, null);
			}
			
			final LinearLayout linear_massage = _view.findViewById(R.id.linear_massage);
			final androidx.cardview.widget.CardView cardview_massge = _view.findViewById(R.id.cardview_massge);
			final TextView textview_time = _view.findViewById(R.id.textview_time);
			final LinearLayout linear2 = _view.findViewById(R.id.linear2);
			final TextView textview_massge = _view.findViewById(R.id.textview_massge);
			
			textview_time.setVisibility(View.GONE);
			cardview_massge.setRadius((float)20);
			cardview_massge.setCardElevation((float)2);
			if (_data.get((int)_position).containsKey("from")) {
				if (_data.get((int)_position).get("from").toString().equals((FirebaseAuth.getInstance().getCurrentUser() != null ? FirebaseAuth.getInstance().getCurrentUser().getUid() : ""))) {
					linear_massage.setGravity(Gravity.RIGHT);
					linear2.setBackgroundColor(0xFFEEEEEE);
					if (_data.get((int)_position).containsKey("massage")) {
						textview_massge.setText(_data.get((int)_position).get("massage").toString());
					}
				} else {
					linear_massage.setGravity(Gravity.LEFT);
					linear2.setBackgroundColor(0xFFB0BEC5);
					if (_data.get((int)_position).containsKey("massage")) {
						textview_massge.setText(_data.get((int)_position).get("massage").toString());
					}
				}
				linear_massage.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						if (_data.get((int)_position).containsKey("id")) {
							textview_time.setText(_TimeBlind(t, _data.get((int)_position).get("id").toString()));
							if (textview_time.getVisibility() == View.VISIBLE) {
								textview_time.setVisibility(View.GONE);
							} else {
								textview_time.setVisibility(View.VISIBLE);
							}
						}
					}
				});
			}
			
			return _view;
		}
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