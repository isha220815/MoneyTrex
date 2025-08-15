import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Component } from '@angular/core';
import { UserServiceService } from 'src/app/user-service.service';

@Component({
  selector: 'app-report',
  templateUrl: './report.component.html',
  styleUrls: ['./report.component.css']
})
export class ReportComponent {

  public msg:String =""
  public translist:any="";
  public months:String[]=[]

  constructor(private http:HttpClient,private userSer:UserServiceService) {
     this.months=["Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"]
  }

  public showTrans(myform:any){
    const token = this.userSer.getUserInfo().token;
    const headers=new HttpHeaders({'Content-type':'application/json','Authorization':'Bearer '+token});
    this.http.post("http://localhost:8080/auth/cust/searchtrans",myform.value,{headers}).subscribe((result:any)=>{
      if(result.status)
        console.log(result);
        this.translist=result.data;
      this.msg=result.msg;
    })
  }
}
