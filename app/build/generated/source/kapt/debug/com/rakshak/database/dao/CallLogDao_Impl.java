package com.rakshak.database.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.rakshak.database.entities.CallLogEntry;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class CallLogDao_Impl implements CallLogDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<CallLogEntry> __insertionAdapterOfCallLogEntry;

  private final SharedSQLiteStatement __preparedStmtOfClearAll;

  public CallLogDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCallLogEntry = new EntityInsertionAdapter<CallLogEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `call_log` (`id`,`callerNumber`,`riskScore`,`riskLevel`,`signals`,`isCorrelated`,`correlatedSmsScore`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CallLogEntry entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getCallerNumber() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getCallerNumber());
        }
        statement.bindLong(3, entity.getRiskScore());
        if (entity.getRiskLevel() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getRiskLevel());
        }
        if (entity.getSignals() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getSignals());
        }
        final int _tmp = entity.isCorrelated() ? 1 : 0;
        statement.bindLong(6, _tmp);
        statement.bindLong(7, entity.getCorrelatedSmsScore());
        statement.bindLong(8, entity.getTimestamp());
      }
    };
    this.__preparedStmtOfClearAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM call_log";
        return _query;
      }
    };
  }

  @Override
  public Object insertCallLog(final CallLogEntry entry,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfCallLogEntry.insert(entry);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object clearAll(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearAll.acquire();
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfClearAll.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<CallLogEntry>> getAllCallLogs() {
    final String _sql = "SELECT * FROM call_log ORDER BY timestamp DESC LIMIT 100";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"call_log"}, false, new Callable<List<CallLogEntry>>() {
      @Override
      @Nullable
      public List<CallLogEntry> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCallerNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "callerNumber");
          final int _cursorIndexOfRiskScore = CursorUtil.getColumnIndexOrThrow(_cursor, "riskScore");
          final int _cursorIndexOfRiskLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "riskLevel");
          final int _cursorIndexOfSignals = CursorUtil.getColumnIndexOrThrow(_cursor, "signals");
          final int _cursorIndexOfIsCorrelated = CursorUtil.getColumnIndexOrThrow(_cursor, "isCorrelated");
          final int _cursorIndexOfCorrelatedSmsScore = CursorUtil.getColumnIndexOrThrow(_cursor, "correlatedSmsScore");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final List<CallLogEntry> _result = new ArrayList<CallLogEntry>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CallLogEntry _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpCallerNumber;
            if (_cursor.isNull(_cursorIndexOfCallerNumber)) {
              _tmpCallerNumber = null;
            } else {
              _tmpCallerNumber = _cursor.getString(_cursorIndexOfCallerNumber);
            }
            final int _tmpRiskScore;
            _tmpRiskScore = _cursor.getInt(_cursorIndexOfRiskScore);
            final String _tmpRiskLevel;
            if (_cursor.isNull(_cursorIndexOfRiskLevel)) {
              _tmpRiskLevel = null;
            } else {
              _tmpRiskLevel = _cursor.getString(_cursorIndexOfRiskLevel);
            }
            final String _tmpSignals;
            if (_cursor.isNull(_cursorIndexOfSignals)) {
              _tmpSignals = null;
            } else {
              _tmpSignals = _cursor.getString(_cursorIndexOfSignals);
            }
            final boolean _tmpIsCorrelated;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCorrelated);
            _tmpIsCorrelated = _tmp != 0;
            final int _tmpCorrelatedSmsScore;
            _tmpCorrelatedSmsScore = _cursor.getInt(_cursorIndexOfCorrelatedSmsScore);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _item = new CallLogEntry(_tmpId,_tmpCallerNumber,_tmpRiskScore,_tmpRiskLevel,_tmpSignals,_tmpIsCorrelated,_tmpCorrelatedSmsScore,_tmpTimestamp);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getTotalCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM call_log";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getCorrelatedCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM call_log WHERE isCorrelated = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
