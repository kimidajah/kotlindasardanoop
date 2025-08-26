package data

class Address {
    var street : String = ""
    var city : String = ""
    var country : String = "Indonesia"

    constructor(paramStreet : String, paramcity: String) {
        street = paramStreet
        city = paramcity
        println("$street $city $country")
    }

    constructor(paramStreet: String, paramcity: String, paramCountry: String)
    : this(paramStreet, paramcity){
        country = paramCountry
    }

}
