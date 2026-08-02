package com.scottiepowell.menagarium.web.dto; import com.scottiepowell.menagarium.enclosure.EnclosureType; public record EnclosureResponse(String id,String name,EnclosureType type,int animalCount) {}
