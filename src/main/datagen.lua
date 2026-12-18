local json = require 'json'
-- just datagen because i cant figure out java datagen
-- this is... sort of easier...
-- to curseforge & modrinth moderators: 
-- this code is not intended to run ingame! like.. ever!






local lang = {}

function basicblockmodelgen(name)
    local bs = {variants = {}}
    bs.variants[""] = {}
    bs.variants[""].model = "xanthiclabs:block/" .. name
    local bm = {parent = "minecraft:block/cube_all", textures = {all = "xanthiclabs:block/" .. name}}
    local im = {parent = "xanthiclabs:block/" .. name}
    --local file, err = io.open("generated/assets/xanthiclabs/blockstates/" .. name .. ".json", "w")
    --file:write(json.encode(bs))
    --file:close()
    local file, err = io.open("generated/assets/xanthiclabs/models/block/" .. name .. ".json", "w")
    file:write(json.encode(bm))
    file:close()
    local file, err = io.open("generated/assets/xanthiclabs/models/item/" .. name .. ".json", "w")
    file:write(json.encode(im))
    file:close()


    basicitemdefgen(name)

end
function basicitemmodelgen(name)
    local im = {parent = "minecraft:item/generated", textures = {layer0 = "xanthiclabs:item/" .. name}}
    local file, err = io.open("generated/assets/xanthiclabs/models/item/" .. name .. ".json", "w")
    file:write(json.encode(im))
    file:close()
end
function basicitemdefgen(name)
    local im = {model = {type = "minecraft:model", model = "xanthiclabs:item/" .. name}}
    local file, err = io.open("generated/assets/xanthiclabs/items/" .. name .. ".json", "w")
    file:write(json.encode(im))
    file:close()
end
function basicitemgen(name)
    basicitemmodelgen(name)
    basicitemdefgen(name)
end
function toolstyleitemgen(name)
    local im = {parent = "minecraft:item/handheld", textures = {layer0 = "xanthiclabs:item/" .. name}}
    local file, err = io.open("generated/assets/xanthiclabs/models/item/" .. name .. ".json", "w")
    file:write(json.encode(im))
    file:close()
end

function oredatagen(name)

end

function naturalmetalquickgen(name)
    basicitemgen(name .. "_ingot") 
    basicitemgen("raw_" .. name)
    basicblockmodelgen(name .. "_ore")
end
function alloymetalquickgen(name)
    basicitemgen(name .. "_ingot") 
    basicitemgen("raw_" .. name)
    basicblockmodelgen(name .. "_ore")
end




--basicblockmodelgen("solarbed")

naturalmetalquickgen("lead")
naturalmetalquickgen("silver")

--toolstyleitemgen("cobalt_hoe")





