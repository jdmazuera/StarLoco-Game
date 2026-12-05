local npc = Npc(748, 1363)

npc.accessories = {0, 629, 0, 0, 0}

---@param p Player
---@param answer number
function npc:onTalk(p, answer)
    local cell = p:cell()
    local orientation = p:orientation()

    if not (cell == 268 and orientation == 7) then
        p:ask(3165)
        return
    end

    -- Answer -> ghost morph (full_morphs id). A pet ghost (item type 90) is required.
    local morphs = {[6152] = 13, [6153] = 14, [6154] = 12, [6155] = 15}
    if answer == 0 then
        p:ask(6754, {6151, 6225})
    elseif answer == 6151 then
        p:ask(6755, {6152, 6153, 6154, 6155})
    elseif morphs[answer] then
        if not p:hasItemType(90) then
            p:sendLangMessage("other.action.apply.dj.fami")
        else
            p:teleport(8979, 236)
            p:setFullMorph(morphs[answer])
        end
        p:endDialog()
    elseif answer == 6225 then
        p:endDialog()
    end
end

RegisterNPCDef(npc)
