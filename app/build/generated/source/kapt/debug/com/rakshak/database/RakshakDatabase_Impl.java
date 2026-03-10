package com.rakshak.database;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.rakshak.database.dao.CallLogDao;
import com.rakshak.database.dao.CallLogDao_Impl;
import com.rakshak.database.dao.FraudReportDao;
import com.rakshak.database.dao.FraudReportDao_Impl;
import com.rakshak.database.dao.ScanStatsDao;
import com.rakshak.database.dao.ScanStatsDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class RakshakDatabase_Impl extends RakshakDatabase {
  private volatile FraudReportDao _fraudReportDao;

  private volatile ScanStatsDao _scanStatsDao;

  private volatile CallLogDao _callLogDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(2) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `fraud_reports` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `sourceIdentifier` TEXT NOT NULL, `messagePattern` TEXT NOT NULL, `category` TEXT NOT NULL, `reportCount` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `riskScore` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `scan_stats` (`id` INTEGER NOT NULL, `totalScanned` INTEGER NOT NULL, `highRiskCount` INTEGER NOT NULL, `suspiciousCount` INTEGER NOT NULL, `safeCount` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `call_log` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `callerNumber` TEXT NOT NULL, `riskScore` INTEGER NOT NULL, `riskLevel` TEXT NOT NULL, `signals` TEXT NOT NULL, `isCorrelated` INTEGER NOT NULL, `correlatedSmsScore` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'aec334aef1676dffdfa8be05339b874a')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `fraud_reports`");
        db.execSQL("DROP TABLE IF EXISTS `scan_stats`");
        db.execSQL("DROP TABLE IF EXISTS `call_log`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsFraudReports = new HashMap<String, TableInfo.Column>(7);
        _columnsFraudReports.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFraudReports.put("sourceIdentifier", new TableInfo.Column("sourceIdentifier", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFraudReports.put("messagePattern", new TableInfo.Column("messagePattern", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFraudReports.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFraudReports.put("reportCount", new TableInfo.Column("reportCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFraudReports.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFraudReports.put("riskScore", new TableInfo.Column("riskScore", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysFraudReports = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesFraudReports = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoFraudReports = new TableInfo("fraud_reports", _columnsFraudReports, _foreignKeysFraudReports, _indicesFraudReports);
        final TableInfo _existingFraudReports = TableInfo.read(db, "fraud_reports");
        if (!_infoFraudReports.equals(_existingFraudReports)) {
          return new RoomOpenHelper.ValidationResult(false, "fraud_reports(com.rakshak.database.entities.FraudReport).\n"
                  + " Expected:\n" + _infoFraudReports + "\n"
                  + " Found:\n" + _existingFraudReports);
        }
        final HashMap<String, TableInfo.Column> _columnsScanStats = new HashMap<String, TableInfo.Column>(5);
        _columnsScanStats.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanStats.put("totalScanned", new TableInfo.Column("totalScanned", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanStats.put("highRiskCount", new TableInfo.Column("highRiskCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanStats.put("suspiciousCount", new TableInfo.Column("suspiciousCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanStats.put("safeCount", new TableInfo.Column("safeCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysScanStats = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesScanStats = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoScanStats = new TableInfo("scan_stats", _columnsScanStats, _foreignKeysScanStats, _indicesScanStats);
        final TableInfo _existingScanStats = TableInfo.read(db, "scan_stats");
        if (!_infoScanStats.equals(_existingScanStats)) {
          return new RoomOpenHelper.ValidationResult(false, "scan_stats(com.rakshak.database.entities.ScanStats).\n"
                  + " Expected:\n" + _infoScanStats + "\n"
                  + " Found:\n" + _existingScanStats);
        }
        final HashMap<String, TableInfo.Column> _columnsCallLog = new HashMap<String, TableInfo.Column>(8);
        _columnsCallLog.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCallLog.put("callerNumber", new TableInfo.Column("callerNumber", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCallLog.put("riskScore", new TableInfo.Column("riskScore", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCallLog.put("riskLevel", new TableInfo.Column("riskLevel", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCallLog.put("signals", new TableInfo.Column("signals", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCallLog.put("isCorrelated", new TableInfo.Column("isCorrelated", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCallLog.put("correlatedSmsScore", new TableInfo.Column("correlatedSmsScore", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCallLog.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCallLog = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCallLog = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCallLog = new TableInfo("call_log", _columnsCallLog, _foreignKeysCallLog, _indicesCallLog);
        final TableInfo _existingCallLog = TableInfo.read(db, "call_log");
        if (!_infoCallLog.equals(_existingCallLog)) {
          return new RoomOpenHelper.ValidationResult(false, "call_log(com.rakshak.database.entities.CallLogEntry).\n"
                  + " Expected:\n" + _infoCallLog + "\n"
                  + " Found:\n" + _existingCallLog);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "aec334aef1676dffdfa8be05339b874a", "e7f2eeeeffe45254915038cfddbb14b5");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "fraud_reports","scan_stats","call_log");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `fraud_reports`");
      _db.execSQL("DELETE FROM `scan_stats`");
      _db.execSQL("DELETE FROM `call_log`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(FraudReportDao.class, FraudReportDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ScanStatsDao.class, ScanStatsDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CallLogDao.class, CallLogDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public FraudReportDao fraudReportDao() {
    if (_fraudReportDao != null) {
      return _fraudReportDao;
    } else {
      synchronized(this) {
        if(_fraudReportDao == null) {
          _fraudReportDao = new FraudReportDao_Impl(this);
        }
        return _fraudReportDao;
      }
    }
  }

  @Override
  public ScanStatsDao scanStatsDao() {
    if (_scanStatsDao != null) {
      return _scanStatsDao;
    } else {
      synchronized(this) {
        if(_scanStatsDao == null) {
          _scanStatsDao = new ScanStatsDao_Impl(this);
        }
        return _scanStatsDao;
      }
    }
  }

  @Override
  public CallLogDao callLogDao() {
    if (_callLogDao != null) {
      return _callLogDao;
    } else {
      synchronized(this) {
        if(_callLogDao == null) {
          _callLogDao = new CallLogDao_Impl(this);
        }
        return _callLogDao;
      }
    }
  }
}
