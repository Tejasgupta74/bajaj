package com.example.bfhl.service;
import org.springframework.stereotype.Service;
import com.example.bfhl.dto.*;
import java.util.*;

@Service
public class BfhlServiceImpl implements BfhlService {

public ResponseDTO process(RequestDTO request){
 ResponseDTO r=new ResponseDTO();
 List<String> even=new ArrayList<>(), odd=new ArrayList<>(), alpha=new ArrayList<>(), special=new ArrayList<>();
 int sum=0;
 StringBuilder chars=new StringBuilder();

 for(String s:request.getData()){
  if(s.matches("\\d+")){
   int n=Integer.parseInt(s);
   sum+=n;
   if(n%2==0) even.add(s); else odd.add(s);
  } else if(s.matches("[a-zA-Z]+")){
   alpha.add(s.toUpperCase());
   chars.append(s);
  } else special.add(s);
 }

 String rev=chars.reverse().toString();
 StringBuilder out=new StringBuilder();
 for(int i=0;i<rev.length();i++)
  out.append(i%2==0?Character.toUpperCase(rev.charAt(i)):Character.toLowerCase(rev.charAt(i)));

 r.is_success=true;
 r.user_id="tejas_gupta_231099";
 r.email="tejas1230.be23@chitkara.edi.in";
 r.roll_number="2310991230";
 r.odd_numbers=odd;
 r.even_numbers=even;
 r.alphabets=alpha;
 r.special_characters=special;
 r.sum=String.valueOf(sum);
 r.concat_string=out.toString();
 return r;
}
}