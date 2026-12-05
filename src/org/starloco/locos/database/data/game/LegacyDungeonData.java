package org.starloco.locos.database.data.game;

import com.zaxxer.hikari.HikariDataSource;
import org.apache.commons.lang.NotImplementedException;
import org.starloco.locos.database.data.FunctionDAO;
import org.starloco.locos.game.world.World;

import java.sql.SQLException;

/**
 * Dungeon rooms that were never ported to Lua: their fixed monster groups (mobgroups_fix)
 * and their PvM end-of-fight teleports (endfight_action). Only used on maps without
 * Lua static groups, see GameMap.
 */
public class LegacyDungeonData extends FunctionDAO<Object> {
    public LegacyDungeonData(HikariDataSource dataSource) {
        super(dataSource, "mobgroups_fix");
    }

    @Override
    public void loadFully() {
        try {
            getData("SELECT mapid, cellid, groupData, Timer FROM mobgroups_fix", result -> {
                while (result.next())
                    World.world.addGroupFix(result.getInt("mapid") + ";" + result.getInt("cellid"), result.getString("groupData"), result.getInt("Timer"));
            });
            getData("SELECT map, args FROM endfight_action WHERE fighttype = 4 AND action = 0 AND (cond IS NULL OR cond = '')", result -> {
                while (result.next())
                    World.world.addLegacyFightEndTeleport(result.getInt("map"), result.getString("args"));
            });
        } catch (SQLException e) {
            super.sendError(e);
        }
    }

    @Override
    public Object load(int id) { throw new NotImplementedException(); }

    @Override
    public boolean insert(Object entity) { throw new NotImplementedException(); }

    @Override
    public void delete(Object entity) { throw new NotImplementedException(); }

    @Override
    public void update(Object entity) { throw new NotImplementedException(); }

    @Override
    public Class<?> getReferencedClass() { return LegacyDungeonData.class; }
}
