package com.sante.priceindex.room;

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
public final class SanteDatabase_Impl extends SanteDatabase {
  private volatile MandiPriceDao _mandiPriceDao;

  private volatile CalculationReportDao _calculationReportDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `mandi_prices` (`id` TEXT NOT NULL, `productName` TEXT NOT NULL, `price` REAL NOT NULL, `trend` TEXT NOT NULL, `updatedAt` TEXT NOT NULL, `cachedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `calculation_reports` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `productName` TEXT NOT NULL, `effectiveCost` REAL NOT NULL, `recommendedRetailPrice` REAL NOT NULL, `expectedProfit` REAL NOT NULL, `grossSales` REAL NOT NULL, `netProfit` REAL NOT NULL, `totalCost` REAL NOT NULL, `quantity` REAL NOT NULL, `savedAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '3799c12fb6683847351c67bf46d1ab69')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `mandi_prices`");
        db.execSQL("DROP TABLE IF EXISTS `calculation_reports`");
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
        final HashMap<String, TableInfo.Column> _columnsMandiPrices = new HashMap<String, TableInfo.Column>(6);
        _columnsMandiPrices.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMandiPrices.put("productName", new TableInfo.Column("productName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMandiPrices.put("price", new TableInfo.Column("price", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMandiPrices.put("trend", new TableInfo.Column("trend", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMandiPrices.put("updatedAt", new TableInfo.Column("updatedAt", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMandiPrices.put("cachedAt", new TableInfo.Column("cachedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMandiPrices = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMandiPrices = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMandiPrices = new TableInfo("mandi_prices", _columnsMandiPrices, _foreignKeysMandiPrices, _indicesMandiPrices);
        final TableInfo _existingMandiPrices = TableInfo.read(db, "mandi_prices");
        if (!_infoMandiPrices.equals(_existingMandiPrices)) {
          return new RoomOpenHelper.ValidationResult(false, "mandi_prices(com.sante.priceindex.room.MandiPriceEntity).\n"
                  + " Expected:\n" + _infoMandiPrices + "\n"
                  + " Found:\n" + _existingMandiPrices);
        }
        final HashMap<String, TableInfo.Column> _columnsCalculationReports = new HashMap<String, TableInfo.Column>(10);
        _columnsCalculationReports.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationReports.put("productName", new TableInfo.Column("productName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationReports.put("effectiveCost", new TableInfo.Column("effectiveCost", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationReports.put("recommendedRetailPrice", new TableInfo.Column("recommendedRetailPrice", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationReports.put("expectedProfit", new TableInfo.Column("expectedProfit", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationReports.put("grossSales", new TableInfo.Column("grossSales", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationReports.put("netProfit", new TableInfo.Column("netProfit", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationReports.put("totalCost", new TableInfo.Column("totalCost", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationReports.put("quantity", new TableInfo.Column("quantity", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculationReports.put("savedAt", new TableInfo.Column("savedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCalculationReports = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCalculationReports = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCalculationReports = new TableInfo("calculation_reports", _columnsCalculationReports, _foreignKeysCalculationReports, _indicesCalculationReports);
        final TableInfo _existingCalculationReports = TableInfo.read(db, "calculation_reports");
        if (!_infoCalculationReports.equals(_existingCalculationReports)) {
          return new RoomOpenHelper.ValidationResult(false, "calculation_reports(com.sante.priceindex.room.CalculationReportEntity).\n"
                  + " Expected:\n" + _infoCalculationReports + "\n"
                  + " Found:\n" + _existingCalculationReports);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "3799c12fb6683847351c67bf46d1ab69", "1a1d74c00532bbb5a26a0e6b0d45f3fe");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "mandi_prices","calculation_reports");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `mandi_prices`");
      _db.execSQL("DELETE FROM `calculation_reports`");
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
    _typeConvertersMap.put(MandiPriceDao.class, MandiPriceDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CalculationReportDao.class, CalculationReportDao_Impl.getRequiredConverters());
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
  public MandiPriceDao mandiPriceDao() {
    if (_mandiPriceDao != null) {
      return _mandiPriceDao;
    } else {
      synchronized(this) {
        if(_mandiPriceDao == null) {
          _mandiPriceDao = new MandiPriceDao_Impl(this);
        }
        return _mandiPriceDao;
      }
    }
  }

  @Override
  public CalculationReportDao calculationReportDao() {
    if (_calculationReportDao != null) {
      return _calculationReportDao;
    } else {
      synchronized(this) {
        if(_calculationReportDao == null) {
          _calculationReportDao = new CalculationReportDao_Impl(this);
        }
        return _calculationReportDao;
      }
    }
  }
}
