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
import com.rakshak.database.entities.ScanStats;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ScanStatsDao_Impl implements ScanStatsDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ScanStats> __insertionAdapterOfScanStats;

  private final EntityDeletionOrUpdateAdapter<ScanStats> __updateAdapterOfScanStats;

  private final SharedSQLiteStatement __preparedStmtOfIncrementStats;

  public ScanStatsDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfScanStats = new EntityInsertionAdapter<ScanStats>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `scan_stats` (`id`,`totalScanned`,`highRiskCount`,`suspiciousCount`,`safeCount`) VALUES (?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ScanStats entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getTotalScanned());
        statement.bindLong(3, entity.getHighRiskCount());
        statement.bindLong(4, entity.getSuspiciousCount());
        statement.bindLong(5, entity.getSafeCount());
      }
    };
    this.__updateAdapterOfScanStats = new EntityDeletionOrUpdateAdapter<ScanStats>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `scan_stats` SET `id` = ?,`totalScanned` = ?,`highRiskCount` = ?,`suspiciousCount` = ?,`safeCount` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ScanStats entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getTotalScanned());
        statement.bindLong(3, entity.getHighRiskCount());
        statement.bindLong(4, entity.getSuspiciousCount());
        statement.bindLong(5, entity.getSafeCount());
        statement.bindLong(6, entity.getId());
      }
    };
    this.__preparedStmtOfIncrementStats = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "\n"
                + "        UPDATE scan_stats \n"
                + "        SET totalScanned = totalScanned + 1,\n"
                + "            highRiskCount = highRiskCount + ?,\n"
                + "            suspiciousCount = suspiciousCount + ?,\n"
                + "            safeCount = safeCount + ?\n"
                + "        WHERE id = 1\n"
                + "    ";
        return _query;
      }
    };
  }

  @Override
  public Object insertStats(final ScanStats stats, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfScanStats.insert(stats);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateStats(final ScanStats stats, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfScanStats.handle(stats);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object incrementStats(final int highRisk, final int suspicious, final int safe,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfIncrementStats.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, highRisk);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, suspicious);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, safe);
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
          __preparedStmtOfIncrementStats.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<ScanStats> getStats() {
    final String _sql = "SELECT * FROM scan_stats WHERE id = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"scan_stats"}, false, new Callable<ScanStats>() {
      @Override
      @Nullable
      public ScanStats call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfHighRiskCount = CursorUtil.getColumnIndexOrThrow(_cursor, "highRiskCount");
          final int _cursorIndexOfSuspiciousCount = CursorUtil.getColumnIndexOrThrow(_cursor, "suspiciousCount");
          final int _cursorIndexOfSafeCount = CursorUtil.getColumnIndexOrThrow(_cursor, "safeCount");
          final ScanStats _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpHighRiskCount;
            _tmpHighRiskCount = _cursor.getInt(_cursorIndexOfHighRiskCount);
            final int _tmpSuspiciousCount;
            _tmpSuspiciousCount = _cursor.getInt(_cursorIndexOfSuspiciousCount);
            final int _tmpSafeCount;
            _tmpSafeCount = _cursor.getInt(_cursorIndexOfSafeCount);
            _result = new ScanStats(_tmpId,_tmpTotalScanned,_tmpHighRiskCount,_tmpSuspiciousCount,_tmpSafeCount);
          } else {
            _result = null;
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
  public Object getStatsSync(final Continuation<? super ScanStats> $completion) {
    final String _sql = "SELECT * FROM scan_stats WHERE id = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ScanStats>() {
      @Override
      @Nullable
      public ScanStats call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfHighRiskCount = CursorUtil.getColumnIndexOrThrow(_cursor, "highRiskCount");
          final int _cursorIndexOfSuspiciousCount = CursorUtil.getColumnIndexOrThrow(_cursor, "suspiciousCount");
          final int _cursorIndexOfSafeCount = CursorUtil.getColumnIndexOrThrow(_cursor, "safeCount");
          final ScanStats _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpHighRiskCount;
            _tmpHighRiskCount = _cursor.getInt(_cursorIndexOfHighRiskCount);
            final int _tmpSuspiciousCount;
            _tmpSuspiciousCount = _cursor.getInt(_cursorIndexOfSuspiciousCount);
            final int _tmpSafeCount;
            _tmpSafeCount = _cursor.getInt(_cursorIndexOfSafeCount);
            _result = new ScanStats(_tmpId,_tmpTotalScanned,_tmpHighRiskCount,_tmpSuspiciousCount,_tmpSafeCount);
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
