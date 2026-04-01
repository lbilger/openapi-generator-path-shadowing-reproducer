package com.example

import com.example.api.TagOneApi
import jakarta.enterprise.context.ApplicationScoped
import jakarta.ws.rs.core.Response

@ApplicationScoped
class TagOneResource : TagOneApi {
    override fun getOne(): Response {
        return Response.ok("one").build()
    }

    override fun getTwo(): Response {
        return Response.ok("two").build()
    }
}
