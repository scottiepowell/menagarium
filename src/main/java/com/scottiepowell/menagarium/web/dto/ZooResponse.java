package com.scottiepowell.menagarium.web.dto; import java.util.List; public record ZooResponse(String name,String environment,List<EnclosureResponse> enclosures,int animalCount) {}
