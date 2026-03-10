package com.rakshak.database.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.rakshak.database.entities.FraudReport;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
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
public final class FraudReportDao_Impl implements FraudReportDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<FraudReport> __insertionAdapterOfFraudReport;

  private final EntityDeletionOrUpdateAdapter<FraudReport> __deletionAdapterOfFraudReport;

  private final EntityDeletionOrUpdateAdapter<FraudReport> __updateAdapterOfFraudReport;

  private final SharedSQLiteStatement __preparedStmtOfIncrementReportCount;

  public FraudReportDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfFraudReport = new EntityInsertionAdapter<FraudReport>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `fraud_reports` (`id`,`sourceIdentifier`,`messagePattern`,`category`,`reportCount`,`timestamp`,`riskScore`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final FraudReport entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getSourceIdentifier() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getSourceIdentifier());
        }
        if (entity.getMessagePattern() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getMessagePattern());
        }
        if (entity.getCategory() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getCategory());
        }
        statement.bindLong(5, entity.getReportCount());
        statement.bindLong(6, entity.getTimestamp());
        statement.bindLong(7, entity.getRiskScore());
      }
    };
    this.__deletionAdapterOfFraudReport = new EntityDeletionOrUpdateAdapter<FraudReport>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `fraud_reports` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final FraudReport entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfFraudReport = new EntityDeletionOrUpdateAdapter<FraudReport>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `fraud_reports` SET `id` = ?,`sourceIdentifier` = ?,`messagePattern` = ?,`category` = ?,`reportCount` = ?,`timestamp` = ?,`riskScore` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final FraudReport entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getSourceIdentifier() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getSourceIdentifier());
        }
        if (entity.getMessagePattern() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getMessagePattern());
        }
        if (entity.getCategory() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getCategory());
        }
        statement.bindLong(5, entity.getReportCount());
        statement.bindLong(6, entity.getTimestamp());
        statement.bindLong(7, entity.getRiskScore());
        statement.bindLong(8, entity.getId());
      }
    };
    this.__preparedStmtOfIncrementReportCount = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE fraud_reports SET reportCount = reportCount + 1 WHERE sourceIdentifier = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertFraudReport(final FraudReport report,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfFraudReport.insertAndReturnId(report);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteFraudReport(final FraudReport report,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfFraudReport.handle(report);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateFraudReport(final FraudReport report,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfFraudReport.handle(report);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object incrementReportCount(final String source,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfIncrementReportCount.acquire();
        int _argIndex = 1;
        if (source == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, source);
        }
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
          __preparedStmtOfIncrementReportCount.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<FraudReport>> getAllReports() {
    final String _sql = "SELECT * FROM fraud_reports ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"fraud_reports"}, false, new Callable<List<FraudReport>>() {
      @Override
      @Nullable
      public List<FraudReport> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSourceIdentifier = CursorUtil.getColumnIndexOrThrow(_cursor, "sourceIdentifier");
          final int _cursorIndexOfMessagePattern = CursorUtil.getColumnIndexOrThrow(_cursor, "messagePattern");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfReportCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reportCount");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfRiskScore = CursorUtil.getColumnIndexOrThrow(_cursor, "riskScore");
          final List<FraudReport> _result = new ArrayList<FraudReport>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final FraudReport _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpSourceIdentifier;
            if (_cursor.isNull(_cursorIndexOfSourceIdentifier)) {
              _tmpSourceIdentifier = null;
            } else {
              _tmpSourceIdentifier = _cursor.getString(_cursorIndexOfSourceIdentifier);
            }
            final String _tmpMessagePattern;
            if (_cursor.isNull(_cursorIndexOfMessagePattern)) {
              _tmpMessagePattern = null;
            } else {
              _tmpMessagePattern = _cursor.getString(_cursorIndexOfMessagePattern);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final int _tmpReportCount;
            _tmpReportCount = _cursor.getInt(_cursorIndexOfReportCount);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final int _tmpRiskScore;
            _tmpRiskScore = _cursor.getInt(_cursorIndexOfRiskScore);
            _item = new FraudReport(_tmpId,_tmpSourceIdentifier,_tmpMessagePattern,_tmpCategory,_tmpReportCount,_tmpTimestamp,_tmpRiskScore);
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
  public Object getAllReportsSync(final Continuation<? super List<FraudReport>> $completion) {
    final String _sql = "SELECT * FROM fraud_reports ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<FraudReport>>() {
      @Override
      @NonNull
      public List<FraudReport> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSourceIdentifier = CursorUtil.getColumnIndexOrThrow(_cursor, "sourceIdentifier");
          final int _cursorIndexOfMessagePattern = CursorUtil.getColumnIndexOrThrow(_cursor, "messagePattern");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfReportCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reportCount");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfRiskScore = CursorUtil.getColumnIndexOrThrow(_cursor, "riskScore");
          final List<FraudReport> _result = new ArrayList<FraudReport>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final FraudReport _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpSourceIdentifier;
            if (_cursor.isNull(_cursorIndexOfSourceIdentifier)) {
              _tmpSourceIdentifier = null;
            } else {
              _tmpSourceIdentifier = _cursor.getString(_cursorIndexOfSourceIdentifier);
            }
            final String _tmpMessagePattern;
            if (_cursor.isNull(_cursorIndexOfMessagePattern)) {
              _tmpMessagePattern = null;
            } else {
              _tmpMessagePattern = _cursor.getString(_cursorIndexOfMessagePattern);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final int _tmpReportCount;
            _tmpReportCount = _cursor.getInt(_cursorIndexOfReportCount);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final int _tmpRiskScore;
            _tmpRiskScore = _cursor.getInt(_cursorIndexOfRiskScore);
            _item = new FraudReport(_tmpId,_tmpSourceIdentifier,_tmpMessagePattern,_tmpCategory,_tmpReportCount,_tmpTimestamp,_tmpRiskScore);
            _result.add(_item);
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
  public Object searchReports(final String query,
      final Continuation<? super List<FraudReport>> $completion) {
    final String _sql = "\n"
            + "        SELECT * FROM fraud_reports \n"
            + "        WHERE sourceIdentifier LIKE '%' || ? || '%' \n"
            + "        OR messagePattern LIKE '%' || ? || '%'\n"
            + "        OR category LIKE '%' || ? || '%'\n"
            + "        ORDER BY timestamp DESC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    if (query == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, query);
    }
    _argIndex = 2;
    if (query == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, query);
    }
    _argIndex = 3;
    if (query == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, query);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<FraudReport>>() {
      @Override
      @NonNull
      public List<FraudReport> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSourceIdentifier = CursorUtil.getColumnIndexOrThrow(_cursor, "sourceIdentifier");
          final int _cursorIndexOfMessagePattern = CursorUtil.getColumnIndexOrThrow(_cursor, "messagePattern");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfReportCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reportCount");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfRiskScore = CursorUtil.getColumnIndexOrThrow(_cursor, "riskScore");
          final List<FraudReport> _result = new ArrayList<FraudReport>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final FraudReport _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpSourceIdentifier;
            if (_cursor.isNull(_cursorIndexOfSourceIdentifier)) {
              _tmpSourceIdentifier = null;
            } else {
              _tmpSourceIdentifier = _cursor.getString(_cursorIndexOfSourceIdentifier);
            }
            final String _tmpMessagePattern;
            if (_cursor.isNull(_cursorIndexOfMessagePattern)) {
              _tmpMessagePattern = null;
            } else {
              _tmpMessagePattern = _cursor.getString(_cursorIndexOfMessagePattern);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final int _tmpReportCount;
            _tmpReportCount = _cursor.getInt(_cursorIndexOfReportCount);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final int _tmpRiskScore;
            _tmpRiskScore = _cursor.getInt(_cursorIndexOfRiskScore);
            _item = new FraudReport(_tmpId,_tmpSourceIdentifier,_tmpMessagePattern,_tmpCategory,_tmpReportCount,_tmpTimestamp,_tmpRiskScore);
            _result.add(_item);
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
  public Object getReportBySource(final String source,
      final Continuation<? super FraudReport> $completion) {
    final String _sql = "SELECT * FROM fraud_reports WHERE sourceIdentifier = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (source == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, source);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<FraudReport>() {
      @Override
      @Nullable
      public FraudReport call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSourceIdentifier = CursorUtil.getColumnIndexOrThrow(_cursor, "sourceIdentifier");
          final int _cursorIndexOfMessagePattern = CursorUtil.getColumnIndexOrThrow(_cursor, "messagePattern");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfReportCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reportCount");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfRiskScore = CursorUtil.getColumnIndexOrThrow(_cursor, "riskScore");
          final FraudReport _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpSourceIdentifier;
            if (_cursor.isNull(_cursorIndexOfSourceIdentifier)) {
              _tmpSourceIdentifier = null;
            } else {
              _tmpSourceIdentifier = _cursor.getString(_cursorIndexOfSourceIdentifier);
            }
            final String _tmpMessagePattern;
            if (_cursor.isNull(_cursorIndexOfMessagePattern)) {
              _tmpMessagePattern = null;
            } else {
              _tmpMessagePattern = _cursor.getString(_cursorIndexOfMessagePattern);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final int _tmpReportCount;
            _tmpReportCount = _cursor.getInt(_cursorIndexOfReportCount);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final int _tmpRiskScore;
            _tmpRiskScore = _cursor.getInt(_cursorIndexOfRiskScore);
            _result = new FraudReport(_tmpId,_tmpSourceIdentifier,_tmpMessagePattern,_tmpCategory,_tmpReportCount,_tmpTimestamp,_tmpRiskScore);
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
  public Object getTotalReportCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM fraud_reports";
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
  public LiveData<List<FraudReport>> getRecentReports() {
    final String _sql = "SELECT * FROM fraud_reports ORDER BY timestamp DESC LIMIT 10";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"fraud_reports"}, false, new Callable<List<FraudReport>>() {
      @Override
      @Nullable
      public List<FraudReport> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSourceIdentifier = CursorUtil.getColumnIndexOrThrow(_cursor, "sourceIdentifier");
          final int _cursorIndexOfMessagePattern = CursorUtil.getColumnIndexOrThrow(_cursor, "messagePattern");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfReportCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reportCount");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfRiskScore = CursorUtil.getColumnIndexOrThrow(_cursor, "riskScore");
          final List<FraudReport> _result = new ArrayList<FraudReport>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final FraudReport _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpSourceIdentifier;
            if (_cursor.isNull(_cursorIndexOfSourceIdentifier)) {
              _tmpSourceIdentifier = null;
            } else {
              _tmpSourceIdentifier = _cursor.getString(_cursorIndexOfSourceIdentifier);
            }
            final String _tmpMessagePattern;
            if (_cursor.isNull(_cursorIndexOfMessagePattern)) {
              _tmpMessagePattern = null;
            } else {
              _tmpMessagePattern = _cursor.getString(_cursorIndexOfMessagePattern);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final int _tmpReportCount;
            _tmpReportCount = _cursor.getInt(_cursorIndexOfReportCount);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final int _tmpRiskScore;
            _tmpRiskScore = _cursor.getInt(_cursorIndexOfRiskScore);
            _item = new FraudReport(_tmpId,_tmpSourceIdentifier,_tmpMessagePattern,_tmpCategory,_tmpReportCount,_tmpTimestamp,_tmpRiskScore);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
