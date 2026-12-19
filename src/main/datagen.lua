local json = require 'json'
-- just datagen because i cant figure out java datagen
-- this is... sort of easier...
-- to curseforge & modrinth moderators: 
-- this code is not intended to run ingame! like.. ever!






local lang = {}
local rocks = {}
function namegenwithautocaps(path, name)
    local finalname = ""
    for i=1, #name do
        local letter = name:sub(i, i)
        local prevletter = name:sub(i-1, i-1)

        if letter == "_" then
            finalname = finalname .. " "
        elseif prevletter == "_" or i == 1 then
            finalname = finalname .. string.upper(letter)
        else
            finalname = finalname .. letter
        end
        

    end
    lang[path] = finalname
end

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
    namegenwithautocaps("block.xanthiclabs." .. name, name)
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
    namegenwithautocaps("item.xanthiclabs." .. name, name)
end
function toolstyleitemgen(name)
    local im = {parent = "minecraft:item/handheld", textures = {layer0 = "xanthiclabs:item/" .. name}}
    local file, err = io.open("generated/assets/xanthiclabs/models/item/" .. name .. ".json", "w")
    file:write(json.encode(im))
    file:close()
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
naturalmetalquickgen("tin")
naturalmetalquickgen("aluminum")
naturalmetalquickgen("tungsten")
naturalmetalquickgen("titanium")
naturalmetalquickgen("nickel")
naturalmetalquickgen("chromium")
naturalmetalquickgen("uranium")
naturalmetalquickgen("thorium")

--toolstyleitemgen("cobalt_hoe")





local file, err = io.open("generated/assets/xanthiclabs/lang/en_us.json", "w")
file:write(json.encode(lang))
file:close()